// 원본: python/백준/다이나믹 프로그래밍/17070 파이프 옮기기 1.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[][] board = new int[n][n];
        for (int inputRow = 0; inputRow < board.length; inputRow++) {
            for (int inputCol = 0; inputCol < board[inputRow].length; inputCol++) {
                board[inputRow][inputCol] = scanner.nextInt();
            }
        }
        long[][][] dp = new long[n][n][3];
        dp[0][1][0] = 1; // 0: 가로, 1: 세로, 2: 대각선
        for (int r = 0; r < n; r++) {
            for (int c = 1; c < n; c++) {
                if (board[r][c] != 0) {
                    continue;
                }
                if (c + 1 < n && board[r][c + 1] == 0) {
                    dp[r][c + 1][0] += dp[r][c][0] + dp[r][c][2];
                }
                if (r + 1 < n && board[r + 1][c] == 0) {
                    dp[r + 1][c][1] += dp[r][c][1] + dp[r][c][2];
                }
                if (r + 1 < n && c + 1 < n && board[r + 1][c] == 0 && board[r][c + 1] == 0
                    && board[r + 1][c + 1] == 0) {
                    dp[r + 1][c + 1][2] += dp[r][c][0] + dp[r][c][1] + dp[r][c][2];
                }
            }
        }
        out.append(dp[n - 1][n - 1][0] + dp[n - 1][n - 1][1] + dp[n - 1][n - 1][2]);
        System.out.print(out);
    }
}
