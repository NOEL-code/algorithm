// 원본: python/백준/자료구조/스택, 집합/9012 괄호.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int tests = scanner.nextInt();
        for (int repeat1 = 0; repeat1 < tests; repeat1++) {
            int balance = 0;
            boolean valid = true;
            for (char ch : scanner.next().toCharArray()) {
                if (ch == '(') {
                    balance += 1;
                } else {
                    balance += -1;
                }
                if (balance < 0) {
                    valid = false;
                }
            }
            if (valid && balance == 0) {
                out.append("YES").append('\n');
            } else {
                out.append("NO").append('\n');
            }
        }
        System.out.print(out);
    }
}
