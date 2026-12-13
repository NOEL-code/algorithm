// 원본: python/백준/백트래킹/1182 부분수열의 합.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        target = scanner.nextInt();
        numbers = new int[n];
        for (int inputIndex = 0; inputIndex < numbers.length; inputIndex++) {
            numbers[inputIndex] = scanner.nextInt();
        }
        subset(0, 0);
        if (target == 0) {
            out.append(count - (1));
        } else {
            out.append(count - (0));
        }
        System.out.print(out);
    }

    static int[] numbers;
    static int target;
    static int count;
    static void subset(int index, int sum) {
        if (index == numbers.length) {
            if (sum == target) {
                count++;
            }
            return;
        }
        subset(index + 1, sum);
        subset(index + 1, sum + numbers[index]);
    }
}
