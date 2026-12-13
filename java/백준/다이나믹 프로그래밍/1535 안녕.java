// 원본: python/백준/다이나믹 프로그래밍/1535 안녕.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] loss = new int[n];
        for (int inputIndex = 0; inputIndex < loss.length; inputIndex++) {
            loss[inputIndex] = scanner.nextInt();
        }
        int[] joy = new int[n];
        for (int inputIndex = 0; inputIndex < joy.length; inputIndex++) {
            joy[inputIndex] = scanner.nextInt();
        }
        int[] dp = new int[100];
        for (int i = 0; i < n; i++) {
            for (int health = 99; health >= loss[i]; health--) {
                dp[health] = Math.max(dp[health], dp[health - loss[i]] + joy[i]);
            }
        }
        out.append(dp[99]);
        System.out.print(out);
    }
}
