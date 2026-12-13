// 원본: python/백준/부르트 포스/1065 한수.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int count = 0;
        for (int value = 1; value <= n; value++) {
            String digits = Integer.toString(value);
            boolean valid = true;
            for (int i = 2; i < digits.length(); i++) {
                if (digits.charAt(i) - digits.charAt(i - 1)
                    != digits.charAt(1) - digits.charAt(0)) {
                    valid = false;
                }
            }
            if (valid) {
                count++;
            }
        }
        out.append(count);
        System.out.print(out);
    }
}
