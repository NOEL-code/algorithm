// 원본: python/백준/그래프/다이젝스트라/11779 최소비용 구하기 2.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        List<List<int[]>> edges = weightedGraph(n);

        for (int repeat1 = 0; repeat1 < m; repeat1++) {
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            int cost = scanner.nextInt();
            edges.get(a).add(new int[] {b, cost});
        }
        int start = scanner.nextInt();
        int end = scanner.nextInt();
        long[] distance = dijkstra(edges, start);
        out.append(distance[end]).append('\n');
        List<Integer> path = new ArrayList<>();
        for (int node = end; node != 0; node = previous[node]) {
            path.add(node);
        }
        Collections.reverse(path);
        out.append(path.size()).append('\n');
        for (int node : path) {
            out.append(node).append(' ');
        }
        System.out.print(out);
    }

    static int[] previous;

    static List<List<int[]>> weightedGraph(int n) {
        List<List<int[]>> result = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            result.add(new ArrayList<>());
        }
        return result;
    }

    static final long INF = Long.MAX_VALUE / 4;
    static long[] dijkstra(List<List<int[]>> edges, int start) {
        previous = new int[edges.size()];
        long[] distance = new long[edges.size()];
        Arrays.fill(distance, INF);
        distance[start] = 0;
        PriorityQueue<long[]> queue = new PriorityQueue<>(new ValueComparator());
        queue.add(new long[] {start, 0});
        while (!queue.isEmpty()) {
            long[] current = queue.poll();
            int node = (int) current[0];
            if (current[1] != distance[node]) {
                continue;
            }
            for (int[] edge : edges.get(node)) {
                long cost = current[1] + edge[1];
                if (cost < distance[edge[0]]) {
                    previous[edge[0]] = node;
                    distance[edge[0]] = cost;
                    queue.add(new long[] {edge[0], cost});
                }
            }
        }
        return distance;
    }

    // 정렬 기준: compare가 음수이면 first를 앞에 놓습니다.
    static class ValueComparator implements Comparator<long[]> {
        @Override
        public int compare(long[] first, long[] second) {
            return Long.compare(first[1], second[1]);
        }
    }
}
