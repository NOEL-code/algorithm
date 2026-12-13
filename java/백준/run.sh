#!/usr/bin/env bash
# 문제 파일 하나를 임시 디렉터리의 Main.java로 복사해서 실행합니다.
set -euo pipefail

if [[ $# -ne 1 ]]; then
    printf '사용법: bash java/백준/run.sh "분류/문제번호 문제명.java" < input.txt\n' >&2
    exit 2
fi

base_dir="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")" && pwd)"
source_file="$1"
if [[ ! -f "$source_file" ]]; then
    source_file="$base_dir/$1"
fi
if [[ ! -f "$source_file" || "$source_file" != *.java ]]; then
    printf 'Java 파일을 찾을 수 없습니다: %s\n' "$1" >&2
    exit 2
fi

work_dir="$(mktemp -d "${TMPDIR:-/tmp}/boj-java.XXXXXX")"
trap 'rm -rf -- "$work_dir"' EXIT
cp -- "$source_file" "$work_dir/Main.java"
javac --release 17 -encoding UTF-8 -d "$work_dir" "$work_dir/Main.java"
java -cp "$work_dir" Main
