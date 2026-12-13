// 원본: python/백준/재귀/1914 하노이 탑.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.math.BigInteger;
import java.util.Scanner;

public class Main {
    static final StringBuilder out = new StringBuilder();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        out.append(BigInteger.ONE.shiftLeft(n).subtract(BigInteger.ONE)).append('\n');
        if (n <= 20) {
            hanoi(n, 1, 3, 2);
        }
        System.out.print(out);
    }

    static void hanoi(int n, int from, int to, int via) {
        if (n == 0) {
            return;
        }
        hanoi(n - 1, from, via, to);
        out.append(from).append(' ').append(to).append('\n');
        hanoi(n - 1, via, to, from);
    }
}
