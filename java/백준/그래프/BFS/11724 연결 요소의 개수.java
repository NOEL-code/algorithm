// 원본: python/백준/그래프/BFS/11724 연결 요소의 개수.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
// 변환 참고: 원본에 연속으로 있던 BFS·DFS 중 BFS 한 개로 정리했습니다.
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        List<List<Integer>> edges = graph(n);
        for (int repeat1 = 0; repeat1 < m; repeat1++) {
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            edges.get(a).add(b);
            edges.get(b).add(a);
        }
        boolean[] visited = new boolean[n + 1];
        int count = 0;
        for (int start = 1; start <= n; start++) {
            if (!visited[start]) {
                count++;
                Deque<Integer> queue = new ArrayDeque<>();
                queue.add(start);
                visited[start] = true;
                while (!queue.isEmpty()) {
                    int node = queue.remove();
                    for (int next : edges.get(node)) {
                        if (!visited[next]) {
                            visited[next] = true;
                            queue.add(next);
                        }
                    }
                }
            }
        }
        out.append(count);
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
