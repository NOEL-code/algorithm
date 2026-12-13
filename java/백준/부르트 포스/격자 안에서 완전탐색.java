// 원본: python/백준/부르트 포스/격자 안에서 완전탐색.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[][] grid = new int[n][n];
        for (int inputRow = 0; inputRow < grid.length; inputRow++) {
            for (int inputCol = 0; inputCol < grid[inputRow].length; inputCol++) {
                grid[inputRow][inputCol] = scanner.nextInt();
            }
        }
        long[][] downRight = new long[n + 1][n + 1];
        long[][] downLeft = new long[n + 1][n + 1];
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                downRight[r + 1][c + 1] = grid[r][c] + downRight[r][c];
                downLeft[r + 1][c] = grid[r][c] + downLeft[r][c + 1];
            }
        }
        long best = -1_000_000_000_000_000_000L;
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                for (int a = 1; r + a < n && c + a < n; a++) {
                    for (int b = 1; r + a + b < n && c - b >= 0; b++) {
                        int rr = r + a;
                        int rc = c + a;
                        int br = r + a + b;
                        int bc = c + a - b;
                        int lr = r + b;
                        int lc = c - b;
                        long sum = downRight[rr + 1][rc + 1] - downRight[r][c]
                            + downLeft[br + 1][bc] - downLeft[rr][rc + 1]
                            + downRight[br + 1][bc + 1] - downRight[lr][lc] + downLeft[lr + 1][lc]
                            - downLeft[r][c + 1] - grid[r][c] - grid[rr][rc] - grid[br][bc]
                            - grid[lr][lc];
                        best = Math.max(best, sum);
                    }
                }
            }
        }
        out.append(best);
        System.out.print(out);
    }
}
