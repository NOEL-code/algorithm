// 원본: python/백준/다이나믹 프로그래밍/1149 RGB거리.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] dp = new int[3];
        for (int i = 0; i < n; i++) {
            int[] costs = new int[3];
            for (int inputIndex = 0; inputIndex < costs.length; inputIndex++) {
                costs[inputIndex] = scanner.nextInt();
            }
            int[] next = new int[3];
            for (int color = 0; color < 3; color++) {
                next[color] = costs[color] + Math.min(dp[(color + 1) % 3], dp[(color + 2) % 3]);
            }
            dp = next;
        }
        out.append(Math.min(dp[0], Math.min(dp[1], dp[2])));
        System.out.print(out);
    }
}
