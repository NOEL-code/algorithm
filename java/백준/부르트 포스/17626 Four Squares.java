// 원본: python/백준/부르트 포스/17626 Four Squares.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int answer = 4;
        if (square(n)) {
            answer = 1;
        } else {
            for (int i = 1; i * i <= n; i++) {
                if (square(n - i * i)) {
                    answer = 2;
                    break;
                }
            }
            if (answer == 4) {
                int reduced = n;
                while (reduced % 4 == 0) {
                    reduced /= 4;
                }
                if (reduced % 8 != 7) {
                    answer = 3;
                }
            }
        }
        out.append(answer);
        System.out.print(out);
    }

    static boolean square(int n) {
        int root = (int) Math.sqrt(n);
        return root * root == n;
    }
}
