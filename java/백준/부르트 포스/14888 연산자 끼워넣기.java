// 원본: python/백준/부르트 포스/14888 연산자 끼워넣기.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
// 변환 참고: 두 폴더의 같은 문제에 완성된 백트래킹 풀이를 사용했습니다.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        numbers = new int[n];
        for (int inputIndex = 0; inputIndex < numbers.length; inputIndex++) {
            numbers[inputIndex] = scanner.nextInt();
        }
        operators = new int[4];
        for (int inputIndex = 0; inputIndex < operators.length; inputIndex++) {
            operators[inputIndex] = scanner.nextInt();
        }
        calculate(1, numbers[0]);
        out.append(maximum).append('\n').append(minimum);
        System.out.print(out);
    }

    static int[] numbers;
    static int[] operators;
    static int minimum = Integer.MAX_VALUE;
    static int maximum = Integer.MIN_VALUE;
    static void calculate(int index, int total) {
        if (index == numbers.length) {
            minimum = Math.min(minimum, total);
            maximum = Math.max(maximum, total);
            return;
        }
        for (int op = 0; op < 4; op++) {
            if (operators[op] > 0) {
                operators[op]--;
                int next = total;
                switch (op) {
                    case 0:
                        next += numbers[index];
                        break;
                    case 1:
                        next -= numbers[index];
                        break;
                    case 2:
                        next *= numbers[index];
                        break;
                    case 3:
                        next /= numbers[index];
                        break; // Java 정수 나눗셈은 0 방향으로 버립니다.
                }
                calculate(index + 1, next);
                operators[op]++;
            }
        }
    }
}
