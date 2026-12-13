// 원본: python/백준/다이나믹 프로그래밍/12865 평범한 베낭.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int capacity = scanner.nextInt();
        int[] dp = new int[capacity + 1];
        for (int repeat1 = 0; repeat1 < n; repeat1++) {
            int weight = scanner.nextInt();
            int value = scanner.nextInt();
            for (int w = capacity; w >= weight; w--) {
                dp[w] = Math.max(dp[w], dp[w - weight] + value);
            }
        }
        out.append(dp[capacity]);
        System.out.print(out);
    }
}
