# 코딩테스트 Java 기본 구현 모음

각 `.java` 파일은 JDK 표준 라이브러리만 사용합니다. `solve()`의 실행 예제를 보고 필요한 메서드를 제출 코드에 복사하세요. 입력은 `BufferedReader`, 출력은 `StringBuilder`와 `BufferedWriter`를 사용합니다.

저장소 루트에서 파일 하나씩 실행합니다.

```bash
bash java/run.sh "library/coding_test/dfs.java"
bash java/run.sh "library/coding_test/bfs.java"
bash java/run.sh "library/coding_test/dijkstra.java"
bash java/run.sh "library/coding_test/binary_search.java"
```

정점은 1~N, 배열·격자 인덱스는 0부터 시작합니다. 실행 스크립트에 파일 경로를 주면 해당 파일의 `main()`을 실행합니다.

| 상황 | 파일과 메서드 | 전제·반환값 |
|---|---|---|
| DFS, 연결 요소 | [dfs.java](dfs.java): `dfsRecursive`, `dfsStack`, `countComponents` | 깊은 그래프는 스택 버전 사용 |
| 같은 비용의 최단 거리 | [bfs.java](bfs.java): `bfs`, `gridBfs` | 시작 거리 0, 도달 불가능 -1, 격자 1=통로 |
| 음수가 없는 가중치 | [dijkstra.java](dijkstra.java): `dijkstra` | 거리 배열, 도달 불가능 `INF` |
| 이진 탐색 | [binary_search.java](binary_search.java): `binarySearchFor`, `binarySearchRecursive`, `lowerBound`, `upperBound` | 오름차순 배열; 일치 없음 -1 |
| 단조 판정으로 답 찾기 | [binary_search.java](binary_search.java): `firstTrue`, `maxCableLength` | `firstTrue`에 `LongPredicate` 전달 |
| 순열·조합 | [backtracking.java](backtracking.java): `permutations`, `combinations` | 선택 후 복구, 결과마다 리스트 복사 |
| 유니온 파인드·MST | [union_find.java](union_find.java): `DSU`, `kruskal` | 간선 `{비용, 정점A, 정점B}`, 연결 불가능 null |
| 위상 정렬 | [topological_sort.java](topological_sort.java): `topologicalSort` | 사이클이 있으면 null |
| 누적 합·투 포인터 | [array_patterns.java](array_patterns.java): `prefixSum`, `findPair`, `minSubarrayLength`, `maxWindowSum` | 연속 구간 최소 길이는 양수 배열 전용 |
| 동전·배낭·LIS | [dp.java](dp.java): `minCoins`, `knapsack`, `lisLength` | 배낭은 역순 갱신, LIS는 엄격한 증가 |

`lowerBound`는 target 이상인 첫 위치, `upperBound`는 target 초과인 첫 위치입니다. 둘 다 배열 길이를 반환할 수 있습니다. `firstTrue`의 판정은 false에서 true로 한 번만 바뀌어야 하며, 답이 없으면 최초 오른쪽 경계 + 1을 반환합니다.

구간 합은 `prefix[right] - prefix[left]`로 `[left, right)`를 계산합니다. 합·거리·비용은 `int` 범위를 넘을 수 있으므로 `long`을 사용합니다. 재귀 DFS는 깊은 입력에서 `StackOverflowError`가 날 수 있습니다. 라이브러리 예제의 불리언·배열·없는 값은 Java 표기법인 `true`/`false`, `[...]`, `null`을 사용합니다.
