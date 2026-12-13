// 원본: python/백준/백트래킹/15663 N과 M (9).py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    static final StringBuilder out = new StringBuilder();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        n = scanner.nextInt();
        m = scanner.nextInt();
        values = new int[n];
        for (int inputIndex = 0; inputIndex < values.length; inputIndex++) {
            values[inputIndex] = scanner.nextInt();
        }
        path = new int[m];
        used = new boolean[n];
        Arrays.sort(values);
        search(0, 0);
        System.out.print(out);
    }

    static int n;
    static int m;
    static int[] values;
    static int[] path;
    static boolean[] used;
    static void search(int depth, int start) {
        if (depth == m) {
            for (int value : path) {
                out.append(value).append(' ');
            }
            out.append('\n');
            return;
        }
        boolean hasPrevious = false;
        int previous = 0;
        for (int i = 0; i < n; i++) {
            if (used[i] || (hasPrevious && values[i] == previous)) {
                continue;
            }
            path[depth] = values[i];
            used[i] = true;
            search(depth + 1, 0);
            used[i] = false;
            previous = values[i];
            hasPrevious = true;
        }
    }
}
