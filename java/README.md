# Python 사용자용 Java 알고리즘 연습

이 폴더의 Java 파일 222개는 기본 문법으로 읽고 따라 쓸 수 있도록 정리했습니다.

- `백준/`: Python 풀이에 대응하는 Java 파일 213개. 각 파일을 단독으로 실행합니다.
- `library/coding_test/`: BFS, DFS, 이분 탐색 등 기본 구현 예제 9개.

## 코드에서 사용하는 기준

입력은 표준 `Scanner`를 직접 사용합니다. 배열도 `for`문 안에서 하나씩 읽습니다. 입력용 사용자 정의 클래스나 배열 입력 함수를 따로 만들지 않습니다.

```java
Scanner scanner = new Scanner(System.in);
int n = scanner.nextInt();
int[] numbers = new int[n];

for (int i = 0; i < n; i++) {
    numbers[i] = scanner.nextInt();
}
```

`Scanner`를 사용하려면 파일 위에 `import java.util.Scanner;`를 적습니다. Python의 `int(input())`와 달리 `nextInt()`는 공백이나 줄바꿈으로 나뉜 정수 하나를 읽습니다.

반복문과 조건문에는 항상 `{ }`를 씁니다. 변수 선언은 한 줄에 하나씩 적습니다. 삼항식·람다식·스트림 대신 `if/else`와 일반 반복문을 쓰며, `values[index++]`처럼 여러 동작을 섞지 않습니다.

```java
values[index] = number;
index++;
```

## 자주 보는 Python과 Java 표현

| Python | Java | 의미 |
| --- | --- | --- |
| `len(values)` | `values.length` | 배열의 길이 |
| `len(items)` | `items.size()` | List·Set·Map의 크기 |
| `values[i]` | `values[i]` | 배열의 i번째 값 |
| `items[i]` | `items.get(i)` | List의 i번째 값 |
| `items.append(value)` | `items.add(value)` | List 끝에 추가 |
| `for value in values:` | `for (int value : values) { ... }` | 원소를 하나씩 읽는 기본 반복문 |
| `def bfs(...):` | `static void bfs(...) { ... }` | 값을 반환하지 않는 메서드 |
| `True`, `False`, `None` | `true`, `false`, `null` | 참, 거짓, 값 없음 |

숫자 배열은 `int[]`, 좌표 두 개는 `int[] position = {row, col};`로 표현할 수 있습니다. 그래프 탐색에서 큐에 넣는 좌표도 이런 배열입니다. `Queue`, `ArrayDeque`, `ArrayList`는 직접 구현한 입력 도구가 아니라 Java 표준 자료구조입니다.

정렬 기준이 여러 개인 문제는 `Comparator` 클래스로 비교 순서를 적습니다. `compare(first, second)`가 음수이면 `first`가 먼저, 양수이면 `second`가 먼저입니다.

## 실행과 검증

백준 풀이의 실행·제출 방법은 [백준 안내](백준/README.md), 알고리즘 예제는 [기본 구현 안내](library/coding_test/README.md)를 참고하세요.

```bash
bash java/백준/run.sh "그래프/BFS/1012 유기농 배추.java" < input.txt
python3 java/백준/verify.py
```

학습용 입력은 `Scanner`로 통일했습니다. 입력이 매우 많을 때의 실행 속도는 별도 문제이므로, 실제 제출에서 시간 제한에 걸리면 `BufferedReader`와 `StringTokenizer`를 직접 사용하는 입력 방식을 적용할 수 있습니다.
