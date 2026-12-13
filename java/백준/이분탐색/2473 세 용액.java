// 원본: python/백준/이분탐색/2473 세 용액.py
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
        Arrays.sort(a);
        long best = Long.MAX_VALUE;
        int x = 0;
        int y = 0;
        int z = 0;
        for (int i = 0; i < n - 2; i++) {
            int left = i + 1;
            int right = n - 1;
            while (left < right) {
                long sum = (long) a[i] + a[left] + a[right];
                if (Math.abs(sum) < best) {
                    best = Math.abs(sum);
                    x = a[i];
                    y = a[left];
                    z = a[right];
                }
                if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        out.append(x).append(' ').append(y).append(' ').append(z);
        System.out.print(out);
    }
}
