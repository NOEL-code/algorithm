# 백준 Java 풀이

파일명과 공개 클래스명은 `Boj_문제번호` 형식으로 맞춥니다. Java로 옮긴 풀이는 첫 줄에 Python 원본 경로가 있습니다.

입력이 있는 문제는 `BufferedReader`로 읽고, 공백으로 구분된 값은 `StringTokenizer`로 나눕니다. 출력은 `StringBuilder`에 모은 뒤 `BufferedWriter`로 씁니다. 코드는 공백 4칸으로 들여쓰고 조건문과 반복문에 중괄호를 사용합니다.

격자 완전탐색, 겹쳐지지 않는 두 직사각형, 대관람차, Trie는 문제 번호가 없는 연습 예제입니다.

## 실행과 제출

JDK 17 이상에서 저장소 루트를 기준으로 실행합니다.

```bash
bash java/백준/run.sh "그래프/BFS/Boj_2178.java" < input.txt
bash java/백준/run.sh "java/백준/그리디/Boj_11399.java" < input.txt
```

백준에 제출할 때는 `package` 선언을 지우고 공개 클래스명을 `Main`으로 바꾼 뒤 Java 17을 선택합니다.

## 검증

```bash
python3 java/백준/verify.py
python3 java/백준/verify.py --problem 9465
python3 java/백준/verify.py --compile-only
```

검증기는 각 파일을 Java 17 기준으로 컴파일한 뒤 `tests/cases.json`의 입출력 사례를 실행합니다. Java 변환 전체 검증은 `python3 scripts/check_java_migration.py`로 실행합니다.
