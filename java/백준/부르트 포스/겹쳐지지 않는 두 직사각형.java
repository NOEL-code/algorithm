// 원본: python/백준/부르트 포스/겹쳐지지 않는 두 직사각형.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        long[][] prefix = new long[n + 1][m + 1];
        for (int r = 1; r <= n; r++) {
            for (int c = 1; c <= m; c++) {
                prefix[r][c] =
                    scanner.nextInt() + prefix[r - 1][c] + prefix[r][c - 1] - prefix[r - 1][c - 1];
            }
        }
        // 겹치지 않는 두 직사각형은 가로 또는 세로 경계선으로 분리할 수 있습니다.
        long[] top = new long[n];
        long[] bottom = new long[n];
        long[] left = new long[m];
        long[] right = new long[m];
        Arrays.fill(top, Long.MIN_VALUE / 4);
        Arrays.fill(bottom, Long.MIN_VALUE / 4);
        Arrays.fill(left, Long.MIN_VALUE / 4);
        Arrays.fill(right, Long.MIN_VALUE / 4);
        for (int r1 = 0; r1 < n; r1++) {
            for (int r2 = r1; r2 < n; r2++) {
                for (int c1 = 0; c1 < m; c1++) {
                    for (int c2 = c1; c2 < m; c2++) {
                        long sum = prefix[r2 + 1][c2 + 1] - prefix[r1][c2 + 1] - prefix[r2 + 1][c1]
                            + prefix[r1][c1];
                        top[r2] = Math.max(top[r2], sum);
                        bottom[r1] = Math.max(bottom[r1], sum);
                        left[c2] = Math.max(left[c2], sum);
                        right[c1] = Math.max(right[c1], sum);
                    }
                }
            }
        }
        for (int i = 1; i < n; i++) {
            top[i] = Math.max(top[i], top[i - 1]);
        }
        for (int i = n - 2; i >= 0; i--) {
            bottom[i] = Math.max(bottom[i], bottom[i + 1]);
        }
        for (int i = 1; i < m; i++) {
            left[i] = Math.max(left[i], left[i - 1]);
        }
        for (int i = m - 2; i >= 0; i--) {
            right[i] = Math.max(right[i], right[i + 1]);
        }
        long answer = -Long.MAX_VALUE;
        for (int i = 0; i + 1 < n; i++) {
            answer = Math.max(answer, top[i] + bottom[i + 1]);
        }
        for (int i = 0; i + 1 < m; i++) {
            answer = Math.max(answer, left[i] + right[i + 1]);
        }
        out.append(answer);
        System.out.print(out);
    }
}
