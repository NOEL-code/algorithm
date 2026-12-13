// 원본: python/백준/다이나믹 프로그래밍/11659 구간 합 구하기 4.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        long[] prefix = new long[n + 1];
        for (int i = 1; i <= n; i++) {
            prefix[i] = prefix[i - 1] + scanner.nextInt();
        }
        for (int repeat1 = 0; repeat1 < m; repeat1++) {
            int left = scanner.nextInt();
            int right = scanner.nextInt();
            out.append(prefix[right] - prefix[left - 1]).append('\n');
        }
        System.out.print(out);
    }
}
