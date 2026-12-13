// 원본: python/백준/다이나믹 프로그래밍/9184 신나는 함수 실행.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            int c = scanner.nextInt();
            if (a == -1 && b == -1 && c == -1) {
                break;
            }
            out.append("w(")
                .append(a)
                .append(", ")
                .append(b)
                .append(", ")
                .append(c)
                .append(") = ")
                .append(w(a, b, c))
                .append('\n');
        }
        System.out.print(out);
    }

    static int[][][] memo = new int[21][21][21];
    static int w(int a, int b, int c) {
        if (a <= 0 || b <= 0 || c <= 0) {
            return 1;
        }
        if (a > 20 || b > 20 || c > 20) {
            return w(20, 20, 20);
        }
        if (memo[a][b][c] != 0) {
            return memo[a][b][c];
        }
        if (a < b && b < c) {
            memo[a][b][c] = w(a, b, c - 1) + w(a, b - 1, c - 1) - w(a, b - 1, c);
            return memo[a][b][c];
        }
        memo[a][b][c] =
            w(a - 1, b, c) + w(a - 1, b - 1, c) + w(a - 1, b, c - 1) - w(a - 1, b - 1, c - 1);
        return memo[a][b][c];
    }
}
