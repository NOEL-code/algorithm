// 원본: python/백준/그래프/BFS/2606 바이러스.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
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
        for (int start = 1; start <= 1; start++) {
            if (!visited[start]) {
                Deque<Integer> queue = new ArrayDeque<>();
                queue.add(start);
                visited[start] = true;
                while (!queue.isEmpty()) {
                    int node = queue.remove();
                    count++;
                    for (int next : edges.get(node)) {
                        if (!visited[next]) {
                            visited[next] = true;
                            queue.add(next);
                        }
                    }
                }
            }
        }
        out.append(count - 1);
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
