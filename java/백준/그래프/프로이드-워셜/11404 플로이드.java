// 원본: python/백준/그래프/프로이드-워셜/11404 플로이드.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        long inf = 1_000_000_000_000L;
        long[][] distance = new long[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(distance[i], inf);
            distance[i][i] = 0;
        }
        for (int repeat1 = 0; repeat1 < m; repeat1++) {
            int a = scanner.nextInt() - 1;
            int b = scanner.nextInt() - 1;
            long cost = scanner.nextLong();
            distance[a][b] = Math.min(distance[a][b], cost);
        }
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    distance[i][j] = Math.min(distance[i][j], distance[i][k] + distance[k][j]);
                }
            }
        }
        for (long[] row : distance) {
            for (long value : row) {
                if (value == inf) {
                    out.append(0).append(' ');
                } else {
                    out.append(value).append(' ');
                }
            }
            out.append('\n');
        }
        System.out.print(out);
    }
}
