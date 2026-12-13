// 원본: python/백준/다이나믹 프로그래밍/2156 포도주 시식.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] wine = new int[n + 1];
        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            wine[i] = scanner.nextInt();
        }
        for (int i = 1; i <= n; i++) {
            if (i >= 2) {
                dp[i] = Math.max(dp[i - 1], wine[i] + (dp[i - 2]));
            } else {
                dp[i] = Math.max(dp[i - 1], wine[i] + (0));
            }
            if (i >= 2) {
                if (i >= 3) {
                    dp[i] = Math.max(dp[i], wine[i] + wine[i - 1] + (dp[i - 3]));
                } else {
                    dp[i] = Math.max(dp[i], wine[i] + wine[i - 1] + (0));
                }
            }
        }
        out.append(dp[n]);
        System.out.print(out);
    }
}
