// 원본: python/백준/백트래킹/1759 암호 만들기.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    static final StringBuilder out = new StringBuilder();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        length = scanner.nextInt();
        int count = scanner.nextInt();
        letters = new char[count];
        password = new char[length];
        for (int i = 0; i < count; i++) {
            letters[i] = scanner.next().charAt(0);
        }
        Arrays.sort(letters);
        passwords(0, 0, 0);
        System.out.print(out);
    }

    static int length;
    static char[] letters;
    static char[] password;
    static void passwords(int depth, int start, int vowels) {
        if (depth == length) {
            if (vowels >= 1 && length - vowels >= 2) {
                out.append(password).append('\n');
            }
            return;
        }
        for (int i = start; i < letters.length; i++) {
            password[depth] = letters[i];
            if ("aeiou".indexOf(letters[i]) >= 0) {
                passwords(depth + 1, i + 1, vowels + (1));
            } else {
                passwords(depth + 1, i + 1, vowels + (0));
            }
        }
    }
}
