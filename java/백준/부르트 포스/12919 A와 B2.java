// 원본: python/백준/부르트 포스/12919 A와 B2.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        source = scanner.next();
        if (possible(scanner.next())) {
            out.append(1);
        } else {
            out.append(0);
        }
        System.out.print(out);
    }

    static String source;
    static boolean possible(String target) {
        if (target.length() == source.length()) {
            return source.equals(target);
        }
        if (target.endsWith("A") && possible(target.substring(0, target.length() - 1))) {
            return true;
        }
        return target.startsWith("B")
            && possible(new StringBuilder(target.substring(1)).reverse().toString());
    }
}
