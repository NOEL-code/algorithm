// 원본: python/백준/자료구조/덱, 큐/1406 에디터.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        StringBuilder left = new StringBuilder(scanner.next());
        StringBuilder right = new StringBuilder();
        int n = scanner.nextInt();
        for (int repeat1 = 0; repeat1 < n; repeat1++) {
            String command = scanner.next();
            if (command.equals("L") && left.length() > 0) {
                right.append(left.charAt(left.length() - 1));
                left.setLength(left.length() - 1);
            } else if (command.equals("D") && right.length() > 0) {
                left.append(right.charAt(right.length() - 1));
                right.setLength(right.length() - 1);
            } else if (command.equals("B") && left.length() > 0) {
                left.setLength(left.length() - 1);
            } else if (command.equals("P")) {
                left.append(scanner.next());
            }
        }
        out.append(left).append(right.reverse());
        System.out.print(out);
    }
}
