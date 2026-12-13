// 원본: python/백준/자료구조/덱, 큐/5430 AC.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int tests = scanner.nextInt();
        for (int repeat1 = 0; repeat1 < tests; repeat1++) {
            String commands = scanner.next();
            int n = scanner.nextInt();
            String raw = scanner.next();
            String[] values;
            if (n == 0) {
                values = new String[0];
            } else {
                values = raw.substring(1, raw.length() - 1).split(",");
            }
            int left = 0;
            int right = n;
            boolean reversed = false;
            boolean error = false;
            for (char command : commands.toCharArray()) {
                if (command == 'R') {
                    reversed = !reversed;
                } else if (left == right) {
                    error = true;
                    break;
                } else if (reversed) {
                    right--;
                } else {
                    left++;
                }
            }
            if (error) {
                out.append("error\n");
            } else {
                out.append('[');
                for (int i = 0; i < right - left; i++) {
                    if (i > 0) {
                        out.append(',');
                    }
                    if (reversed) {
                        out.append(values[right - 1 - i]);
                    } else {
                        out.append(values[left + i]);
                    }
                }
                out.append("]\n");
            }
        }
        System.out.print(out);
    }
}
