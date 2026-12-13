// 원본: python/백준/백트래킹/15683 감시.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        n = scanner.nextInt();
        m = scanner.nextInt();
        int[][] board = new int[n][m];
        for (int inputRow = 0; inputRow < board.length; inputRow++) {
            for (int inputCol = 0; inputCol < board[inputRow].length; inputCol++) {
                board[inputRow][inputCol] = scanner.nextInt();
            }
        }
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < m; c++) {
                if (board[r][c] >= 1 && board[r][c] <= 5) {
                    cameras.add(new int[] {r, c, board[r][c]});
                }
            }
        }
        watch(0, board);
        out.append(answer);
        System.out.print(out);
    }

    static int n;
    static int m;
    static int answer = Integer.MAX_VALUE;
    static List<int[]> cameras = new ArrayList<>();
    static int[] dr = {-1, 0, 1, 0};
    static int[] dc = {0, 1, 0, -1};
    static int[][][] directions = {{}, {{0}, {1}, {2}, {3}}, {{0, 2}, {1, 3}},
        {{0, 1}, {1, 2}, {2, 3}, {3, 0}}, {{0, 1, 2}, {1, 2, 3}, {2, 3, 0}, {3, 0, 1}},
        {{0, 1, 2, 3}}};
    static void watch(int index, int[][] board) {
        if (index == cameras.size()) {
            int blind = 0;
            for (int[] row : board) {
                for (int value : row) {
                    if (value == 0) {
                        blind++;
                    }
                }
            }
            answer = Math.min(answer, blind);
            return;
        }
        int[] camera = cameras.get(index);
        for (int[] option : directions[camera[2]]) {
            int[][] next = new int[n][];
            for (int r = 0; r < n; r++) {
                next[r] = board[r].clone();
            }
            for (int direction : option) {
                int r = camera[0] + dr[direction];
                int c = camera[1] + dc[direction];
                while (r >= 0 && r < n && c >= 0 && c < m && next[r][c] != 6) {
                    if (next[r][c] == 0) {
                        next[r][c] = -1;
                    }
                    r += dr[direction];
                    c += dc[direction];
                }
            }
            watch(index + 1, next);
        }
    }
}
