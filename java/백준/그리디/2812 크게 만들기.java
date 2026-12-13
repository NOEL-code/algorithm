// 원본: python/백준/그리디/2812 크게 만들기.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int k = scanner.nextInt();
        int remaining = k;
        char[] digits = scanner.next().toCharArray();
        char[] stack = new char[n];
        int size = 0;
        for (char digit : digits) {
            while (size > 0 && remaining > 0 && stack[size - 1] < digit) {
                size--;
                remaining--;
            }
            stack[size] = digit;
            size++;
        }
        out.append(stack, 0, n - k);
        System.out.print(out);
    }
}
