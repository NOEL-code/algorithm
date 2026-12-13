// 원본: python/백준/이분탐색/2467 용액.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
// 변환 참고: 최솟값 초기화를 Long.MAX_VALUE로 바꾸어 합의 절댓값이 10억 이상인 경우를 처리했습니다.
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
        int left = 0;
        int right = n - 1;
        int first = 0;
        int second = 0;
        long best = Long.MAX_VALUE;
        while (left < right) {
            long sum = (long) a[left] + a[right];
            if (Math.abs(sum) < best) {
                best = Math.abs(sum);
                first = a[left];
                second = a[right];
            }
            if (sum < 0) {
                left++;
            } else {
                right--;
            }
        }
        out.append(first).append(' ').append(second);
        System.out.print(out);
    }
}
