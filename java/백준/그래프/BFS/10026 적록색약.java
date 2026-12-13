// 원본: python/백준/그래프/BFS/10026 적록색약.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        char[][] board = new char[n][];
        for (int r = 0; r < n; r++) {
            board[r] = scanner.next().toCharArray();
        }
        out.append(regions(board)).append(' ');
        for (char[] row : board) {
            for (int c = 0; c < n; c++) {
                if (row[c] == 'G') {
                    row[c] = 'R';
                }
            }
        }
        out.append(regions(board));
        System.out.print(out);
    }

    static int[] dr = {1, -1, 0, 0};
    static int[] dc = {0, 0, 1, -1};

    static int regions(char[][] board) {
        int n = board.length;
        int count = 0;
        boolean[][] visited = new boolean[n][n];
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (!visited[r][c]) {
                    count++;
                    Deque<Integer> queue = new ArrayDeque<>();
                    queue.add(r * n + c);
                    visited[r][c] = true;
                    while (!queue.isEmpty()) {
                        int pos = queue.remove();
                        int cr = pos / n;
                        int cc = pos % n;
                        for (int d = 0; d < 4; d++) {
                            int nr = cr + dr[d];
                            int nc = cc + dc[d];
                            if (nr >= 0 && nr < n && nc >= 0 && nc < n && !visited[nr][nc]
                                && board[nr][nc] == board[r][c]) {
                                visited[nr][nc] = true;
                                queue.add(nr * n + nc);
                            }
                        }
                    }
                }
            }
        }
        return count;
    }
}
