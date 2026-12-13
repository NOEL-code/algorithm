// 원본: python/백준/그래프/DFS/1167 트리의 지름.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        List<List<int[]>> edges = weightedGraph(n);
        for (int i = 0; i < n; i++) {
            int node = scanner.nextInt();
            while (true) {
                int next = scanner.nextInt();
                if (next == -1) {
                    break;
                }
                edges.get(node).add(new int[] {next, scanner.nextInt()});
            }
        }
        out.append(farthest(edges, (int) farthest(edges, 1)[0])[1]);
        System.out.print(out);
    }

    static List<List<int[]>> weightedGraph(int n) {
        List<List<int[]>> result = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            result.add(new ArrayList<>());
        }
        return result;
    }

    static long[] farthest(List<List<int[]>> edges, int start) {
        long[] distance = new long[edges.size()];
        Arrays.fill(distance, -1);
        distance[start] = 0;
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(start);
        int farthest = start;
        while (!queue.isEmpty()) {
            int node = queue.remove();
            if (distance[node] > distance[farthest]) {
                farthest = node;
            }
            for (int[] edge : edges.get(node)) {
                if (distance[edge[0]] < 0) {
                    distance[edge[0]] = distance[node] + edge[1];
                    queue.add(edge[0]);
                }
            }
        }
        return new long[] {farthest, distance[farthest]};
    }
}
