// 원본: python/백준/그래프/DFS/4803 트리.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
// 변환 참고: 연결 요소 전체를 방문하고 간선 수를 세어 사이클 판정 중 조기 반환으로 인한 누락을
// 방지합니다.
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int test = 0;
        while (true) {
            int n = scanner.nextInt();
            int m = scanner.nextInt();
            if (n == 0 && m == 0) {
                break;
            }
            List<List<Integer>> edges = graph(n);
            for (int repeat1 = 0; repeat1 < m; repeat1++) {
                int a = scanner.nextInt();
                int b = scanner.nextInt();
                edges.get(a).add(b);
                edges.get(b).add(a);
            }
            boolean[] visited = new boolean[n + 1];
            int trees = 0;
            for (int start = 1; start <= n; start++) {
                if (!visited[start]) {
                    int vertices = 0;
                    int degreeSum = 0;
                    Deque<Integer> queue = new ArrayDeque<>();
                    queue.add(start);
                    visited[start] = true;
                    while (!queue.isEmpty()) {
                        int node = queue.remove();
                        vertices++;
                        degreeSum += edges.get(node).size();
                        for (int next : edges.get(node)) {
                            if (!visited[next]) {
                                visited[next] = true;
                                queue.add(next);
                            }
                        }
                    }
                    if (degreeSum == 2 * (vertices - 1)) {
                        trees++;
                    }
                }
            }
            test++;
            out.append("Case ").append(test).append(": ");
            if (trees == 0) {
                out.append("No trees.");
            } else if (trees == 1) {
                out.append("There is one tree.");
            } else {
                out.append("A forest of ").append(trees).append(" trees.");
            }
            out.append('\n');
        }
        System.out.print(out);
    }

    static List<List<Integer>> graph(int n) {
        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            result.add(new ArrayList<>());
        }
        return result;
    }
}
