#!/usr/bin/env python3
"""각 풀이를 독립 컴파일하고 저장된 입출력 사례로 검증합니다. Python 3.9+, JDK 17+."""
import argparse
import concurrent.futures
import json
from pathlib import Path
import re
import subprocess
import tempfile

ROOT = Path(__file__).resolve().parent


def normalize(text, comparison):
    if comparison == "lines":
        return [line.rstrip() for line in text.rstrip("\n").splitlines()]
    return text.split()


def verify(source, cases, compile_only):
    relative = source.relative_to(ROOT).as_posix()
    try:
        with tempfile.TemporaryDirectory(prefix="boj-verify-") as directory:
            text = source.read_text(encoding="utf-8")
            package = re.search(r"^package ([\w.]+);", text, re.MULTILINE)
            entry = re.search(r"^(?:public )?class (\w+)\s*\{", text, re.MULTILINE)
            if not entry:
                return relative, 0, "실행할 클래스를 찾을 수 없습니다."
            class_name = f"{package[1]}.{entry[1]}" if package else entry[1]
            compiled = subprocess.run(
                ["javac", "--release", "17", "-encoding", "UTF-8", "-d", directory, str(source)],
                capture_output=True, text=True, timeout=60,
            )
            if compiled.returncode:
                return relative, 0, "컴파일 실패:\n" + compiled.stderr
            if compile_only:
                return relative, 0, None
            matching = [case for case in cases if case["file"] == relative]
            if not matching:
                return relative, 0, "검증 사례가 없습니다."
            for index, case in enumerate(matching, 1):
                run = subprocess.run(
                    ["java", "-Xmx512m", "-cp", directory, class_name],
                    input=case["input"], capture_output=True, text=True, timeout=15,
                )
                if run.returncode:
                    return relative, index - 1, "실행 실패:\n" + run.stderr
                mode = case.get("comparison", "tokens")
                if normalize(run.stdout, mode) != normalize(case["expected"], mode):
                    return relative, index - 1, (
                        f"사례 {index} 불일치\n기대: {case['expected']!r}\n실제: {run.stdout!r}"
                    )
            return relative, len(matching), None
    except (OSError, subprocess.TimeoutExpired) as error:
        return relative, 0, str(error)


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--problem", help="문제 번호 또는 파일명 시작 부분으로 선택 (예: 9465)")
    parser.add_argument("--compile-only", action="store_true")
    parser.add_argument("--jobs", type=int, default=4)
    args = parser.parse_args()
    if args.jobs < 1:
        parser.error("--jobs는 1 이상이어야 합니다.")
    sources = sorted(ROOT.rglob("*.java"))
    if args.problem:
        sources = [source for source in sources
                   if source.stem.startswith(args.problem)
                   or source.stem.removeprefix("Boj_").startswith(args.problem)]
    if not sources:
        parser.error("선택된 Java 파일이 없습니다.")
    cases = json.loads((ROOT / "tests/cases.json").read_text(encoding="utf-8"))
    passed = failed = count = 0
    with concurrent.futures.ThreadPoolExecutor(max_workers=args.jobs) as pool:
        futures = [pool.submit(verify, source, cases, args.compile_only) for source in sources]
        for future in concurrent.futures.as_completed(futures):
            name, checked, error = future.result()
            count += checked
            if error:
                failed += 1
                print(f"FAIL {name}\n{error}", flush=True)
            else:
                passed += 1
            if (passed + failed) % 50 == 0:
                print(f"진행: {passed + failed}/{len(sources)} 파일", flush=True)
    print(f"통과 {passed}/{len(sources)} 파일, 입출력 {count}건, 실패 {failed}건")
    return 1 if failed else 0


if __name__ == "__main__":
    raise SystemExit(main())
