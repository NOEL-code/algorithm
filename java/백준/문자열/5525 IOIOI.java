// 원본: python/백준/문자열/5525 IOIOI.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int length = scanner.nextInt();
        String text = scanner.next();
        int matched = 0;
        int answer = 0;
        int i = 0;
        while (i + 2 < length) {
            if (text.charAt(i) == 'I' && text.charAt(i + 1) == 'O' && text.charAt(i + 2) == 'I') {
                matched++;
                if (matched >= n) {
                    answer++;
                }
                i += 2;
            } else {
                matched = 0;
                i++;
            }
        }
        out.append(answer);
        System.out.print(out);
    }
}
