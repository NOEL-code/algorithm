#!/usr/bin/env bash
set -euo pipefail

if [[ $# -eq 0 ]]; then
    echo '사용법: bash java/run.sh 백준/수학/Boj_1193.java < input.txt' >&2
    exit 2
fi

script_dir=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
source_file=$1
shift
if [[ ! -f "$source_file" ]]; then
    source_file="$script_dir/$source_file"
fi
if [[ ! -f "$source_file" || "$source_file" != *.java ]]; then
    echo "Java 파일을 찾을 수 없습니다: $source_file" >&2
    exit 2
fi

main_class=$(awk '
    /^[[:space:]]*package[[:space:]]/ {
        package_name = $2
        sub(/;$/, ".", package_name)
    }
    /^[[:space:]]*([[:alnum:]_]+[[:space:]]+)*class[[:space:]]/ {
        for (i = 1; i < NF; i++) {
            if ($i == "class") {
                class_name = $(i + 1)
                sub(/\{.*/, "", class_name)
                print package_name class_name
                exit
            }
        }
    }
' "$source_file")
if [[ -z "$main_class" ]]; then
    exec java -Dfile.encoding=UTF-8 --source 17 "$source_file" "$@"
fi

work_dir="$(mktemp -d "${TMPDIR:-/tmp}/algorithm-java.XXXXXX")"
trap 'rm -rf -- "$work_dir"' EXIT
javac --release 17 -encoding UTF-8 -d "$work_dir" "$source_file"
java -Dfile.encoding=UTF-8 -cp "$work_dir" "$main_class" "$@"
