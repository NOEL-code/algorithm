// 원본: python/백준/그래프/BFS/11725 트리의 부모 찾기.py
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
        List<List<Integer>> edges = graph(n);
        for (int i = 1; i < n; i++) {
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            edges.get(a).add(b);
            edges.get(b).add(a);
        }
        int[] parent = new int[n + 1];
        parent[1] = -1;
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(1);
        while (!queue.isEmpty()) {
            int node = queue.remove();
            for (int next : edges.get(node)) {
                if (parent[next] == 0) {
                    parent[next] = node;
                    queue.add(next);
                }
            }
        }
        for (int i = 2; i <= n; i++) {
            out.append(parent[i]).append('\n');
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
