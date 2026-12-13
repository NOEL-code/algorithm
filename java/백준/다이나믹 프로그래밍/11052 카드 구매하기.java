// 원본: python/백준/다이나믹 프로그래밍/11052 카드 구매하기.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] prices = new int[n];
        for (int inputIndex = 0; inputIndex < prices.length; inputIndex++) {
            prices[inputIndex] = scanner.nextInt();
        }
        int[] dp = new int[n + 1];
        for (int count = 1; count <= n; count++) {
            for (int pack = 1; pack <= count; pack++) {
                dp[count] = Math.max(dp[count], dp[count - pack] + prices[pack - 1]);
            }
        }
        out.append(dp[n]);
        System.out.print(out);
    }
}
