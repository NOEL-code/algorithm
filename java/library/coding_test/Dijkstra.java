import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * 다익스트라: 음수 간선이 없는 그래프의 한 출발점 최단 거리.
 * O((V + E) log(E + 2)), 단순 그래프에서는 O((V + E) log V).
 */
public class Dijkstra {
    public static final long INF = Long.MAX_VALUE;

    /** 정점 1~N. graph[u] = {{도착 정점, 비용}, ...}. 도달 불가능하면 INF. */
    public static long[] dijkstra(int[][][] graph, int start) {
        long[] distance = new long[graph.length];
        Arrays.fill(distance, INF);
        distance[start] = 0;
        // (거리, 정점) 순서. 뺄셈 비교는 오버플로할 수 있으므로 비교자를 사용한다.
        PriorityQueue<long[]> heap = new PriorityQueue<>(new DistanceComparator());
        heap.offer(new long[] {0, start});
        while (!heap.isEmpty()) {
            long[] state = heap.poll();
            long currentDist = state[0];
            int node = (int) state[1];
            if (currentDist > distance[node]) {
                continue;
            } // 오래된 항목 무시
            for (int[] edge : graph[node]) {
                int next = edge[0];
                int weight = edge[1];
                long newDist = currentDist + weight;
                if (newDist < distance[next]) {
                    distance[next] = newDist;
                    heap.offer(new long[] {newDist, next});
                }
            }
        }
        return distance;
    }

    public static void main(String[] args) {
        // 방향 그래프. 무방향이면 반대 방향 간선도 추가한다.
        int[][][] graph = {{}, {{2, 2}, {3, 5}}, {{3, 1}, {4, 4}}, {{4, 1}}, {}, {}};
        long[] distance = dijkstra(graph, 1);
        String[] output = new String[distance.length - 1];
        for (int node = 1; node < distance.length; node++) {
            if (distance[node] == INF) {
                output[node - 1] = "inf";
            } else {
                output[node - 1] = Long.toString(distance[node]);
            }
        }
        System.out.println(Arrays.toString(output)); // [0, 2, 3, 4, inf]
    }

    // 거리부터 비교하고, 거리가 같으면 정점 번호를 비교합니다.
    // 정렬 기준: compare가 음수이면 first를 앞에 놓습니다.
    static class DistanceComparator implements Comparator<long[]> {
        @Override
        public int compare(long[] first, long[] second) {
            if (first[0] != second[0]) {
                return Long.compare(first[0], second[0]);
            }
            return Long.compare(first[1], second[1]);
        }
    }
}
