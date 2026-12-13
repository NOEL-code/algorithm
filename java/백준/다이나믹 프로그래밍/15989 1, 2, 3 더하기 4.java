// 원본: python/백준/다이나믹 프로그래밍/15989 1, 2, 3 더하기 4.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int tests = scanner.nextInt();
        int[] queries = new int[tests];
        for (int inputIndex = 0; inputIndex < queries.length; inputIndex++) {
            queries[inputIndex] = scanner.nextInt();
        }
        int max = queries[0];
        for (int index = 0; index < queries.length; index++) {
            if (queries[index] > max) {
                max = queries[index];
            }
        }
        long[] dp = new long[max + 1];
        dp[0] = 1;
        for (int value = 1; value <= 3; value++) {
            for (int sum = value; sum <= max; sum++) {
                dp[sum] += dp[sum - value];
            }
        }
        for (int query : queries) {
            out.append(dp[query]).append('\n');
        }
        System.out.print(out);
    }
}
