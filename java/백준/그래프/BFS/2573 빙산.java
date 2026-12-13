// 원본: python/백준/그래프/BFS/2573 빙산.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        int[][] board = new int[n][m];
        for (int inputRow = 0; inputRow < board.length; inputRow++) {
            for (int inputCol = 0; inputCol < board[inputRow].length; inputCol++) {
                board[inputRow][inputCol] = scanner.nextInt();
            }
        }
        int year = 0;
        while (true) {
            boolean[][] visited = new boolean[n][m];
            int components = 0;
            for (int sr = 0; sr < n; sr++) {
                for (int sc = 0; sc < m; sc++) {
                    if (board[sr][sc] > 0 && !visited[sr][sc]) {
                        components++;
                        Deque<Integer> queue = new ArrayDeque<>();
                        queue.add(sr * m + sc);
                        visited[sr][sc] = true;
                        while (!queue.isEmpty()) {
                            int pos = queue.remove();
                            int r = pos / m;
                            int c = pos % m;
                            for (int d = 0; d < 4; d++) {
                                int nr = r + dr[d];
                                int nc = c + dc[d];
                                if (nr >= 0 && nr < n && nc >= 0 && nc < m && board[nr][nc] > 0
                                    && !visited[nr][nc]) {
                                    visited[nr][nc] = true;
                                    queue.add(nr * m + nc);
                                }
                            }
                        }
                    }
                }
            }
            if (components != 1) {
                if (components == 0) {
                    out.append(0);
                } else {
                    out.append(year);
                }
                break;
            }
            int[][] next = new int[n][m];
            for (int r = 0; r < n; r++) {
                for (int c = 0; c < m; c++) {
                    if (board[r][c] > 0) {
                        int water = 0;
                        for (int d = 0; d < 4; d++) {
                            int nr = r + dr[d];
                            int nc = c + dc[d];
                            if (nr >= 0 && nr < n && nc >= 0 && nc < m && board[nr][nc] == 0) {
                                water++;
                            }
                        }
                        next[r][c] = Math.max(0, board[r][c] - water);
                    }
                }
            }
            board = next;
            year++;
        }
        System.out.print(out);
    }

    static int[] dr = {1, -1, 0, 0};
    static int[] dc = {0, 0, 1, -1};
}
