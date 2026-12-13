// 원본: python/백준/다이나믹 프로그래밍/9251 LCS.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
// 변환 참고: 입력만 있던 원본에 LCS 동적 계획법을 구현했습니다.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        String a = scanner.next();
        String b = scanner.next();
        int[] dp = new int[b.length() + 1];
        for (int i = 1; i <= a.length(); i++) {
            int diagonal = 0;
            for (int j = 1; j <= b.length(); j++) {
                int previous = dp[j];
                if (a.charAt(i - 1) == b.charAt(j - 1)) {
                    dp[j] = diagonal + 1;
                } else {
                    dp[j] = Math.max(dp[j], dp[j - 1]);
                }
                diagonal = previous;
            }
        }
        out.append(dp[b.length()]);
        System.out.print(out);
    }
}
