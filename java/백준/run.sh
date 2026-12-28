#!/usr/bin/env bash
set -euo pipefail

if [[ $# -ne 1 ]]; then
    printf '사용법: bash java/백준/run.sh "분류/Boj_문제번호.java" < input.txt\n' >&2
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

exec bash "$base_dir/../run.sh" "$source_file"
