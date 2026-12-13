#!/usr/bin/env python3
"""Compile the Java tree and run the saved regression cases."""
from concurrent.futures import ThreadPoolExecutor
from pathlib import Path
import json
import re
import subprocess
import tempfile

ROOT = Path(__file__).resolve().parents[1]
JAVA = ROOT / "java"


def main():
    sources = [p for p in (ROOT / "python").rglob("*")
               if p.is_file() and p.suffix.lower() == ".py"]
    expected = {p.relative_to(ROOT).as_posix() for p in sources}
    migrated = {}
    entry_points = {}
    for file in JAVA.rglob("*.java"):
        path = file.relative_to(JAVA).as_posix()
        text = file.read_text(encoding="utf-8")
        entry = re.search(r"^(?P<public>public )?class (?P<name>\w+)\s*\{", text, re.MULTILINE)
        if not entry:
            raise AssertionError(f"{path}: missing entry class")
        name = entry["name"]
        if name.startswith("Boj_") and (name != file.stem or not entry["public"]):
            raise AssertionError(f"{path}: BOJ filename and public class must match")
        package = re.search(r"^package ([\w.]+);", text, re.MULTILINE)
        entry_points[path] = f"{package[1]}.{name}" if package else name
        source = re.search(r"^// 원본: (python/.+)$", text, re.MULTILINE)
        if not source:
            continue
        original = source[1]
        if original in migrated or Path(original).parent.relative_to("python") != Path(path).parent:
            raise AssertionError(f"{path}: invalid migration path for {original}")
        migrated[original] = path
        for required in ("BufferedReader", "BufferedWriter", "StringBuilder"):
            if required not in text:
                raise AssertionError(f"{path}: missing {required}")
    missing = sorted(expected - migrated.keys())
    if missing:
        raise AssertionError(f"Missing migrations: {missing}")
    if (JAVA / "pratice.js").read_bytes() != (ROOT / "python/pratice.js").read_bytes():
        raise AssertionError("The auxiliary JavaScript file was not preserved")

    fixtures = json.loads((ROOT / "tests/java_migration_cases.json").read_text(encoding="utf-8"))
    # The crawler is checked offline by a Java harness; it never calls the network here.
    uncovered = {migrated[source] for source in expected} - fixtures.keys() - {"pratice.java"}
    if uncovered:
        raise AssertionError(f"Missing regression cases: {sorted(uncovered)}")

    with tempfile.TemporaryDirectory(prefix="java-migration-") as temporary:
        build = Path(temporary)
        subprocess.run(["java", str(ROOT / "scripts/CheckJavaMigration.java"),
                        str(JAVA), str(build)], check=True, cwd=ROOT)

        def run_case(item):
            path, case = item
            result = subprocess.run(["java", "-cp", str(build), entry_points[path]],
                                    input=case["input"], capture_output=True,
                                    text=True, encoding="utf-8", timeout=15)
            if result.returncode or result.stdout.split() != case["output"].split():
                return (f"{path}\ninput: {case['input']!r}\n"
                        f"expected: {case['output']!r}\nactual: {result.stdout!r}\n"
                        f"{result.stderr}")
            return None

        items = [(path, case) for path, cases in fixtures.items() for case in cases]
        with ThreadPoolExecutor(max_workers=4) as pool:
            failures = [error for error in pool.map(run_case, items) if error]
        if failures:
            raise AssertionError("\n\n".join(failures))
        harness = ROOT / "tests/JavaCrawlerCheck.java"
        subprocess.run(["javac", "--release", "17", "-encoding", "UTF-8",
                        "-cp", str(build), "-d", str(build), str(harness)], check=True)
        subprocess.run(["java", "-cp", str(build), "JavaCrawlerCheck"], check=True)
        print(f"PASS: {len(expected)} migrations, {len(items)} output cases, offline crawler checks")


if __name__ == "__main__":
    main()
