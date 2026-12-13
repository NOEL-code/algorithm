// 원본: python/백준/다이나믹 프로그래밍/2579 계단 오르기.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] steps = new int[n + 1];
        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            steps[i] = scanner.nextInt();
        }
        if (n >= 1) {
            dp[1] = steps[1];
        }
        if (n >= 2) {
            dp[2] = steps[1] + steps[2];
        }
        for (int i = 3; i <= n; i++) {
            dp[i] = Math.max(dp[i - 2], dp[i - 3] + steps[i - 1]) + steps[i];
        }
        out.append(dp[n]);
        System.out.print(out);
    }
}
