// 원본: python/백준/그래프/DFS/14500 테트로미노.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        n = scanner.nextInt();
        m = scanner.nextInt();
        board = new int[n][m];
        for (int inputRow = 0; inputRow < board.length; inputRow++) {
            for (int inputCol = 0; inputCol < board[inputRow].length; inputCol++) {
                board[inputRow][inputCol] = scanner.nextInt();
            }
        }
        visited = new boolean[n][m];
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < m; c++) {
                visited[r][c] = true;
                search(r, c, 1, board[r][c]);
                visited[r][c] = false;
                int sum = board[r][c];
                int smallest = Integer.MAX_VALUE;
                int neighbors = 0;
                for (int d = 0; d < 4; d++) {
                    int nr = r + dr[d];
                    int nc = c + dc[d];
                    if (nr >= 0 && nr < n && nc >= 0 && nc < m) {
                        neighbors++;
                        sum += board[nr][nc];
                        smallest = Math.min(smallest, board[nr][nc]);
                    }
                }
                if (neighbors >= 3) {
                    if (neighbors == 4) {
                        answer = Math.max(answer, sum - (smallest));
                    } else {
                        answer = Math.max(answer, sum - (0));
                    }
                }
            }
        }
        out.append(answer);
        System.out.print(out);
    }

    static int n;
    static int m;
    static int answer;
    static int[][] board;
    static boolean[][] visited;
    static int[] dr = {1, -1, 0, 0};
    static int[] dc = {0, 0, 1, -1};
    static void search(int r, int c, int depth, int sum) {
        if (depth == 4) {
            answer = Math.max(answer, sum);
            return;
        }
        for (int d = 0; d < 4; d++) {
            int nr = r + dr[d];
            int nc = c + dc[d];
            if (nr >= 0 && nr < n && nc >= 0 && nc < m && !visited[nr][nc]) {
                visited[nr][nc] = true;
                search(nr, nc, depth + 1, sum + board[nr][nc]);
                visited[nr][nc] = false;
            }
        }
    }
}
