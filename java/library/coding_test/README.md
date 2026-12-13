# 코딩테스트 Java 기본 구현 모음

`python/library/coding_test`의 9개 Python 파일을 같은 알고리즘과 예제로 옮겼습니다. 각 Java 파일은 표준 라이브러리만 사용하고, `main`을 실행하면 원본과 같은 예제의 결과를 출력합니다. Java 8 이상에서 컴파일할 수 있습니다.

| Python 원본 | Java 파일 | 연습 내용 |
|---|---|---|
| `dfs.py` | [Dfs.java](Dfs.java) | 재귀·스택 DFS, 연결 요소 |
| `bfs.py` | [Bfs.java](Bfs.java) | 그래프·격자 최단 거리 |
| `dijkstra.py` | [Dijkstra.java](Dijkstra.java) | 우선순위 큐 최단 거리 |
| `binary_search.py` | [BinarySearch.java](BinarySearch.java) | 이진 탐색, 경계 탐색, 랜선 자르기 |
| `backtracking.py` | [Backtracking.java](Backtracking.java) | 순열·조합 |
| `union_find.py` | [UnionFind.java](UnionFind.java) | 집합 합치기, 크루스칼 |
| `topological_sort.py` | [TopologicalSort.java](TopologicalSort.java) | 선행 작업 순서, 사이클 판별 |
| `array_patterns.py` | [ArrayPatterns.java](ArrayPatterns.java) | 누적 합, 투 포인터, 슬라이딩 윈도우 |
| `dp.py` | [Dp.java](Dp.java) | 최소 동전, 0/1 배낭, LIS |

## 실행 방법

저장소 루트에서 컴파일하고 원하는 클래스를 실행합니다.

```bash
mkdir -p /tmp/algorithm-java-classes
javac -encoding UTF-8 -d /tmp/algorithm-java-classes java/library/coding_test/*.java
java -cp /tmp/algorithm-java-classes BinarySearch
java -cp /tmp/algorithm-java-classes Bfs
```

JDK 11 이상에서는 개별 파일을 바로 실행할 수도 있습니다.

```bash
java java/library/coding_test/BinarySearch.java
```

IDE에서는 원하는 파일의 `main`을 실행하세요. 예제 값과 예상 출력은 각 파일 하단에 있습니다. 백준 제출 시 필요한 메서드와 import를 복사하고 `public class Main` 안에 넣은 뒤 `main`을 문제의 입출력에 맞게 작성하세요. `UnionFind`를 복사할 때는 `static class UnionFind` 형태의 내부 클래스로 넣을 수 있습니다.

## Python에서 달라지는 부분

- 함수 이름은 `binary_search` → `binarySearch`처럼 Java의 camelCase로 바꿨습니다.
- 정점은 1~N, 배열과 격자 좌표는 0부터 시작합니다. `graph[0]`은 빈 배열로 둡니다.
- 일반 그래프는 `int[][]`, 가중 그래프는 `int[][][]`로 표현했습니다. 행마다 길이가 달라도 됩니다. 가중 간선은 `{도착 정점, 비용}`, 크루스칼 간선은 `{비용, 정점A, 정점B}`입니다.
- Python `deque`는 `ArrayDeque`, `heapq`는 `PriorityQueue`를 사용합니다.
- `bisect_left/right`는 `lowerBound/upperBound`입니다. 중복 개수는 두 반환값의 차이입니다.
- Python 정수와 달리 Java 정수에는 범위가 있습니다. 입력 배열은 `int`, 누적 합·최단 거리·배낭 가치 합 등은 `long`을 사용했습니다. 곱셈·뺄셈은 계산 전에 `(long)`으로 변환해야 합니다.
- `None`은 `null`, `True/False`는 `true/false`입니다. `findPair`의 튜플은 `int[]`여서 예제 출력은 `(1, 3)` 대신 `[1, 3]`입니다.
- 다익스트라의 무한대는 `Dijkstra.INF`(`Long.MAX_VALUE`)로 표시하며 예제에서는 `inf`로 출력합니다. `firstSquareAtLeast`는 제곱이 목표값 이상인 첫 정수를 찾는 구체적인 이분 탐색 예제입니다. 답이 없을 때 `right + 1`을 반환하기 위해 반환형이 `long`입니다.
- 배열은 `Arrays.toString(...)`, 2차원 배열은 `Arrays.deepToString(...)`으로 출력합니다. 백트래킹은 `new ArrayList<>(path)`로 경로를 복사합니다.
- 재귀 DFS는 깊은 입력에서 `StackOverflowError`가 날 수 있으므로 스택 버전도 연습하세요. 메서드 주석의 정렬·양수·음수 간선 금지 등 전제 조건은 원본과 같습니다.

## 문법 기준

`java/`의 백준 풀이와 같은 기준을 사용합니다. 모든 반복문·조건문에 중괄호를 쓰고, 변수는 한 줄에 하나씩 선언합니다. 삼항식은 `if/else`, 람다 정렬은 이름이 있는 `Comparator` 클래스로 풀어 씁니다. 함수 객체(`IntPredicate`)를 넘기던 이분 탐색 예제는 조건식을 직접 적는 `firstSquareAtLeast`로 바꿨습니다.

## 문제 입력 연결하기

아래는 `n m` 다음에 무방향 간선 m개가 들어오는 BFS 제출 예시입니다. `Bfs.java`의 `bfs` 메서드를 표시된 위치에 복사하세요. 입력 중에는 크기를 늘릴 수 있는 리스트로 간선을 모은 뒤 배열로 변환합니다.

```java
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    // 여기에 Bfs.java의 bfs 메서드를 복사합니다.
    // 그 메서드에서 사용하는 ArrayDeque, Arrays, Queue도 import합니다.

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();

        List<List<Integer>> adjacency = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adjacency.add(new ArrayList<>());
        }
        for (int i = 0; i < m; i++) {
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            adjacency.get(a).add(b);
            adjacency.get(b).add(a);
        }

        int[][] graph = new int[n + 1][];
        for (int i = 0; i <= n; i++) {
            int neighborCount = adjacency.get(i).size();
            graph[i] = new int[neighborCount];
            for (int j = 0; j < neighborCount; j++) {
                graph[i][j] = adjacency.get(i).get(j);
            }
        }

        int[] distance = bfs(graph, 1);
        System.out.println(distance[n]);
    }
}
```

`Scanner`는 Java가 제공하는 클래스입니다. 입력이 매우 많아 시간이 부족한 경우에는 표준 `BufferedReader`와 `StringTokenizer`를 직접 쓰는 방식으로 바꿀 수 있습니다.
