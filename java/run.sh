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

exec java -Dfile.encoding=UTF-8 --source 17 "$source_file" "$@"
