// 원본: python/백준/다이나믹 프로그래밍/9084 동전.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int tests = scanner.nextInt();
        for (int repeat1 = 0; repeat1 < tests; repeat1++) {
            int inputLength1 = scanner.nextInt();
            int[] coins = new int[inputLength1];
            for (int inputIndex = 0; inputIndex < coins.length; inputIndex++) {
                coins[inputIndex] = scanner.nextInt();
            }
            int target = scanner.nextInt();
            long[] dp = new long[target + 1];
            dp[0] = 1;
            for (int coin : coins) {
                for (int sum = coin; sum <= target; sum++) {
                    dp[sum] += dp[sum - coin];
                }
            }
            out.append(dp[target]).append('\n');
        }
        System.out.print(out);
    }
}
