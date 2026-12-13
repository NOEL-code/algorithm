// 원본: python/백준/이분탐색/1253 좋다.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
// 변환 참고: 원본의 조합 개수 계산을 좋은 수의 개수 계산으로 수정했습니다. 음수와 중복도
// 처리합니다.
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] numbers = new int[n];
        for (int inputIndex = 0; inputIndex < numbers.length; inputIndex++) {
            numbers[inputIndex] = scanner.nextInt();
        }
        Arrays.sort(numbers);
        int answer = 0;
        for (int target = 0; target < n; target++) {
            int left = 0;
            int right = n - 1;
            while (left < right) {
                if (left == target) {
                    left++;
                    continue;
                }
                if (right == target) {
                    right--;
                    continue;
                }
                long sum = (long) numbers[left] + numbers[right];
                if (sum == numbers[target]) {
                    answer++;
                    break;
                }
                if (sum < numbers[target]) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        out.append(answer);
        System.out.print(out);
    }
}
