// 원본: python/백준/그래프/1260 DFS와 BFS.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        int start = scanner.nextInt();
        List<List<Integer>> edges = graph(n);
        for (int repeat1 = 0; repeat1 < m; repeat1++) {
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            edges.get(a).add(b);
            edges.get(b).add(a);
        }
        for (List<Integer> neighbors : edges) {
            Collections.sort(neighbors);
        }
        boolean[] visited = new boolean[n + 1];
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);
        while (!stack.isEmpty()) {
            int node = stack.pop();
            if (visited[node]) {
                continue;
            }
            visited[node] = true;
            out.append(node).append(' ');
            List<Integer> neighbors = edges.get(node);
            for (int i = neighbors.size() - 1; i >= 0; i--) {
                if (!visited[neighbors.get(i)]) {
                    stack.push(neighbors.get(i));
                }
            }
        }
        out.append('\n');
        Arrays.fill(visited, false);
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(start);
        visited[start] = true;
        while (!queue.isEmpty()) {
            int node = queue.remove();
            out.append(node).append(' ');
            for (int next : edges.get(node)) {
                if (!visited[next]) {
                    visited[next] = true;
                    queue.add(next);
                }
            }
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
