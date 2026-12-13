// 원본: python/백준/부르트 포스/12904 A와 B.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        String source = scanner.next();
        StringBuilder target = new StringBuilder(scanner.next());
        while (target.length() > source.length()) {
            char last = target.charAt(target.length() - 1);
            target.setLength(target.length() - 1);
            if (last == 'B') {
                target.reverse();
            }
        }
        if (target.toString().equals(source)) {
            out.append(1);
        } else {
            out.append(0);
        }
        System.out.print(out);
    }
}
