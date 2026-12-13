import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

/** BFS: 모든 간선 비용이 같을 때 최단 거리. 그래프 O(V + E), 격자 O(NM). */
public class Bfs {
    /** 정점 1~N. 시작점 거리는 0, 도달 불가능한 정점은 -1. */
    public static int[] bfs(int[][] graph, int start) {
        int[] distance = new int[graph.length];
        Arrays.fill(distance, -1);
        distance[start] = 0;
        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(start);
        while (!queue.isEmpty()) {
            int node = queue.poll();
            for (int next : graph[node]) {
                if (distance[next] == -1) {
                    // 큐에 넣을 때 방문 처리하여 중복 삽입 방지
                    distance[next] = distance[node] + 1;
                    queue.offer(next);
                }
            }
        }
        return distance;
    }

    /**
     * 비어 있지 않은 직사각형 격자. 1=이동 가능, 0=벽. 좌표는 {행, 열}.
     * start/end는 범위 안이어야 한다. board는 수정하지 않는다.
     * 최소 이동 횟수(시작 칸 제외), 도달 불가능하면 -1.
     */
    public static int gridBfs(int[][] board, int[] start, int[] end) {
        int rows = board.length;
        int cols = board[0].length;
        int sr = start[0];
        int sc = start[1];
        int er = end[0];
        int ec = end[1];
        if (board[sr][sc] == 0 || board[er][ec] == 0) {
            return -1;
        }
        int[][] distance = new int[rows][cols];
        for (int[] row : distance) {
            Arrays.fill(row, -1);
        }
        distance[sr][sc] = 0;
        Queue<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[] {sr, sc});
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            int row = cell[0];
            int col = cell[1];
            if (row == er && col == ec) {
                return distance[row][col];
            }
            for (int[] direction : directions) {
                int nr = row + direction[0];
                int nc = col + direction[1];
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && board[nr][nc] == 1
                    && distance[nr][nc] == -1) {
                    distance[nr][nc] = distance[row][col] + 1;
                    queue.offer(new int[] {nr, nc});
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[][] graph = {{}, {2, 3}, {1, 4}, {1}, {2}, {}};
        int[] distance = bfs(graph, 1);
        System.out.println(Arrays.toString(Arrays.copyOfRange(distance, 1, distance.length)));
        // [0, 1, 1, 2, -1]
        int[][] board = {{1, 0, 1}, {1, 1, 1}, {0, 0, 1}};
        System.out.println(gridBfs(board, new int[] {0, 0}, new int[] {2, 2})); // 4
        // 시작 칸도 세는 문제라면 도달 가능한 결과에만 1을 더한다.
    }
}
