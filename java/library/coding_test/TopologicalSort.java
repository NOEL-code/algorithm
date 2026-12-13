import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/** 위상 정렬: 선행 조건이 있는 작업의 순서. 방향 그래프, O(V + E). */
public class TopologicalSort {
    /** 정점 1~N. 가능한 순서 하나를 반환하며 사이클이 있으면 null. */
    public static List<Integer> topologicalSort(int[][] graph) {
        int n = graph.length - 1;
        int[] indegree = new int[n + 1];
        for (int node = 1; node <= n; node++) {
            for (int next : graph[node]) {
                indegree[next]++;
            }
        }
        Queue<Integer> queue = new ArrayDeque<>();
        for (int node = 1; node <= n; node++) {
            if (indegree[node] == 0) {
                queue.offer(node);
            }
        }
        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int next : graph[node]) {
                indegree[next]--;
                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        // 사이클에 속하거나 그에 의존하는 정점은 처리되지 않는다.
        if (order.size() == n) {
            return order;
        } else {
            return null;
        }
    }

    public static void main(String[] args) {
        int[][] graph = {{}, {3}, {3}, {4}, {}};
        System.out.println(topologicalSort(graph)); // [1, 2, 3, 4]
        System.out.println(topologicalSort(new int[][] {{}, {2}, {1}})); // null: 1 → 2 → 1
        // 매번 가능한 가장 작은 번호를 선택하려면 PriorityQueue를 사용한다.
    }
}
