// 원본: python/백준/정렬/1026 보물.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] a = new int[n];
        for (int inputIndex = 0; inputIndex < a.length; inputIndex++) {
            a[inputIndex] = scanner.nextInt();
        }
        int[] b = new int[n];
        for (int inputIndex = 0; inputIndex < b.length; inputIndex++) {
            b[inputIndex] = scanner.nextInt();
        }
        Arrays.sort(a);
        Arrays.sort(b);
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += a[i] * b[n - 1 - i];
        }
        out.append(sum);
        System.out.print(out);
    }
}
