// 원본: python/백준/재귀/4779 칸토어 집합.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        String token;
        while (scanner.hasNext()) {
            token = scanner.next();
            int n = Integer.parseInt(token);
            int size = 1;
            for (int i = 0; i < n; i++) {
                size *= 3;
            }
            char[] line = new char[size];
            Arrays.fill(line, '-');
            cantor(line, 0, size);
            out.append(line).append('\n');
        }
        System.out.print(out);
    }

    static void cantor(char[] line, int start, int size) {
        if (size == 1) {
            return;
        }
        int third = size / 3;
        Arrays.fill(line, start + third, start + third * 2, ' ');
        cantor(line, start, third);
        cantor(line, start + third * 2, third);
    }
}
