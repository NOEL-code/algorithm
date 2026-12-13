// 원본: python/백준/다이나믹 프로그래밍/30805 사전 순 최대 공통 부분 수열.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int inputLength1 = scanner.nextInt();
        int[] a = new int[inputLength1];
        for (int inputIndex = 0; inputIndex < a.length; inputIndex++) {
            a[inputIndex] = scanner.nextInt();
        }
        int inputLength2 = scanner.nextInt();
        int[] b = new int[inputLength2];
        for (int inputIndex = 0; inputIndex < b.length; inputIndex++) {
            b[inputIndex] = scanner.nextInt();
        }
        List<Integer> answer = new ArrayList<>();
        int ia = 0;
        int ib = 0;
        while (ia < a.length && ib < b.length) {
            int chosen = -1;
            int pa = -1;
            int pb = -1;
            for (int value = 100; value >= 1; value--) {
                int x = ia;
                int y = ib;
                while (x < a.length && a[x] != value) {
                    x++;
                }
                while (y < b.length && b[y] != value) {
                    y++;
                }
                if (x < a.length && y < b.length) {
                    chosen = value;
                    pa = x;
                    pb = y;
                    break;
                }
            }
            if (chosen == -1) {
                break;
            }
            answer.add(chosen);
            ia = pa + 1;
            ib = pb + 1;
        }
        out.append(answer.size()).append('\n');
        for (int value : answer) {
            out.append(value).append(' ');
        }
        System.out.print(out);
    }
}
