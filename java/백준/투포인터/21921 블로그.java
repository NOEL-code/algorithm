// 원본: python/백준/투포인터/21921 블로그.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int width = scanner.nextInt();
        int[] visitors = new int[n];
        for (int inputIndex = 0; inputIndex < visitors.length; inputIndex++) {
            visitors[inputIndex] = scanner.nextInt();
        }
        long sum = 0;
        long best = 0;
        int count = 0;
        for (int i = 0; i < n; i++) {
            sum += visitors[i];
            if (i >= width) {
                sum -= visitors[i - width];
            }
            if (i >= width - 1) {
                if (sum > best) {
                    best = sum;
                    count = 1;
                } else if (sum == best) {
                    count++;
                }
            }
        }
        if (best == 0) {
            out.append("SAD");
        } else {
            out.append(best).append('\n').append(count);
        }
        System.out.print(out);
    }
}
