// 원본: python/백준/재귀/1074 Z.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int row = scanner.nextInt();
        int col = scanner.nextInt();
        long order = 0;
        for (int bit = n - 1; bit >= 0; bit--) {
            int quadrant = ((row >> bit) & 1) * 2 + ((col >> bit) & 1);
            order += quadrant * (1L << (2 * bit));
        }
        out.append(order);
        System.out.print(out);
    }
}
