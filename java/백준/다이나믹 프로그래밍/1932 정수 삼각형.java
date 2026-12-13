// 원본: python/백준/다이나믹 프로그래밍/1932 정수 삼각형.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] dp = new int[n];
        for (int row = 0; row < n; row++) {
            int[] values = new int[row + 1];
            for (int inputIndex = 0; inputIndex < values.length; inputIndex++) {
                values[inputIndex] = scanner.nextInt();
            }
            for (int col = row; col >= 0; col--) {
                if (col == 0) {
                    dp[col] += values[col];
                } else if (col == row) {
                    dp[col] = dp[col - 1] + values[col];
                } else {
                    dp[col] = Math.max(dp[col - 1], dp[col]) + values[col];
                }
            }
        }
        int dpMaximum = dp[0];
        for (int index = 0; index < dp.length; index++) {
            if (dp[index] > dpMaximum) {
                dpMaximum = dp[index];
            }
        }
        out.append(dpMaximum);
        System.out.print(out);
    }
}
