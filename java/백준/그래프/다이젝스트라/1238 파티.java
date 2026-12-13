// 원본: python/백준/그래프/다이젝스트라/1238 파티.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayList;
import java.util.Arrays;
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
        int party = scanner.nextInt();
        List<List<int[]>> edges = weightedGraph(n);
        List<List<int[]>> reverse = weightedGraph(n);
        for (int repeat1 = 0; repeat1 < m; repeat1++) {
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            int cost = scanner.nextInt();
            edges.get(a).add(new int[] {b, cost});
            reverse.get(b).add(new int[] {a, cost});
        }
        long[] from = dijkstra(edges, party);
        long[] to = dijkstra(reverse, party);
        long answer = 0;
        for (int i = 1; i <= n; i++) {
            if (from[i] != INF && to[i] != INF) {
                answer = Math.max(answer, from[i] + to[i]);
            }
        }
        out.append(answer);
        System.out.print(out);
    }

    static List<List<int[]>> weightedGraph(int n) {
        List<List<int[]>> result = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            result.add(new ArrayList<>());
        }
        return result;
    }

    static final long INF = Long.MAX_VALUE / 4;
    static long[] dijkstra(List<List<int[]>> edges, int start) {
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
