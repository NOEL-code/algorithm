import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/** DFS: 연결 여부와 연결 요소. O(V + E). 정점 1~N, graph[0]은 미사용. */
public class Dfs {
    public static List<Integer> dfsRecursive(int[][] graph, int start) {
        boolean[] visited = new boolean[graph.length];
        List<Integer> order = new ArrayList<>();
        dfs(graph, start, visited, order);
        return order;
    }

    private static void dfs(int[][] graph, int node, boolean[] visited, List<Integer> order) {
        visited[node] = true;
        order.add(node);
        for (int next : graph[node]) {
            if (!visited[next]) {
                dfs(graph, next, visited, order);
            }
        }
    }

    /** 깊은 그래프는 StackOverflowError를 피하도록 스택 버전을 사용한다. */
    public static List<Integer> dfsStack(int[][] graph, int start) {
        boolean[] visited = new boolean[graph.length];
        Deque<Integer> stack = new ArrayDeque<>();
        List<Integer> order = new ArrayList<>();
        stack.push(start);
        while (!stack.isEmpty()) {
            int node = stack.pop();
            if (visited[node]) {
                continue;
            } // 같은 정점이 여러 번 들어올 수 있다.
            visited[node] = true;
            order.add(node);
            // LIFO: 역순 삽입해야 재귀 DFS와 방문 순서가 같다.
            for (int i = graph[node].length - 1; i >= 0; i--) {
                int next = graph[node][i];
                if (!visited[next]) {
                    stack.push(next);
                }
            }
        }
        return order;
    }

    /** 무방향 그래프의 연결 요소 개수. 고립된 정점도 하나로 센다. */
    public static int countComponents(int[][] graph) {
        boolean[] visited = new boolean[graph.length];
        int count = 0;
        Deque<Integer> stack = new ArrayDeque<>();
        for (int start = 1; start < graph.length; start++) {
            if (visited[start]) {
                continue;
            }
            count++;
            visited[start] = true;
            stack.push(start);
            while (!stack.isEmpty()) {
                int node = stack.pop();
                for (int next : graph[node]) {
                    if (!visited[next]) {
                        visited[next] = true;
                        stack.push(next);
                    }
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        // 무방향 간선은 양쪽에 저장. 6번 정점은 고립되어 있다.
        int[][] graph = {{}, {2, 3}, {1, 4, 5}, {1}, {2}, {2}, {}};
        System.out.println(dfsRecursive(graph, 1)); // [1, 2, 4, 5, 3]
        System.out.println(dfsStack(graph, 1)); // [1, 2, 4, 5, 3]
        System.out.println(countComponents(graph)); // 2
    }
}
