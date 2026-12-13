// 원본: python/백준/다이나믹 프로그래밍/11660 구간 합 구하기 5.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        long[][] prefix = new long[n + 1][n + 1];
        for (int r = 1; r <= n; r++) {
            for (int c = 1; c <= n; c++) {
                prefix[r][c] =
                    scanner.nextInt() + prefix[r - 1][c] + prefix[r][c - 1] - prefix[r - 1][c - 1];
            }
        }
        for (int repeat1 = 0; repeat1 < m; repeat1++) {
            int r1 = scanner.nextInt();
            int c1 = scanner.nextInt();
            int r2 = scanner.nextInt();
            int c2 = scanner.nextInt();
            out.append(prefix[r2][c2] - prefix[r1 - 1][c2] - prefix[r2][c1 - 1]
                   + prefix[r1 - 1][c1 - 1])
                .append('\n');
        }
        System.out.print(out);
    }
}
