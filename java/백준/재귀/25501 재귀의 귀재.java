// 원본: python/백준/재귀/25501 재귀의 귀재.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int tests = scanner.nextInt();
        for (int repeat1 = 0; repeat1 < tests; repeat1++) {
            String word = scanner.next();
            int left = 0;
            int right = word.length() - 1;
            int calls = 1;
            while (left < right && word.charAt(left) == word.charAt(right)) {
                left++;
                right--;
                calls++;
            }
            if (left >= right) {
                out.append(1).append(' ').append(calls).append('\n');
            } else {
                out.append(0).append(' ').append(calls).append('\n');
            }
        }
        System.out.print(out);
    }
}
