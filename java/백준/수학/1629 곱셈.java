// 원본: python/백준/수학/1629 곱셈.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        long base = scanner.nextLong();
        long exponent = scanner.nextLong();
        long mod = scanner.nextLong();
        long answer = 1 % mod;
        base %= mod;
        while (exponent > 0) {
            if ((exponent & 1) != 0) {
                answer = answer * base % mod;
            }
            base = base * base % mod;
            exponent >>= 1;
        }
        out.append(answer);
        System.out.print(out);
    }
}
