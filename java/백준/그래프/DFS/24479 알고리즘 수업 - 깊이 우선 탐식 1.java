// 원본: python/백준/그래프/DFS/24479 알고리즘 수업 - 깊이 우선 탐식 1.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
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
            neighbors.sort(Comparator.reverseOrder());
        }
        int[] order = new int[n + 1];
        int count = 0;
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);
        while (!stack.isEmpty()) {
            int node = stack.pop();
            if (order[node] != 0) {
                continue;
            }
            count++;
            order[node] = count;
            for (int next : edges.get(node)) {
                if (order[next] == 0) {
                    stack.push(next);
                }
            }
        }
        for (int i = 1; i <= n; i++) {
            out.append(order[i]).append('\n');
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
