// 원본: python/백준/자료구조/스택, 집합/17298 오큰수.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] values = new int[n];
        for (int inputIndex = 0; inputIndex < values.length; inputIndex++) {
            values[inputIndex] = scanner.nextInt();
        }
        int[] answer = new int[n];
        int[] stack = new int[n];
        Arrays.fill(answer, -1);
        int size = 0;
        for (int i = 0; i < n; i++) {
            while (size > 0 && values[stack[size - 1]] < values[i]) {
                size--;
                answer[stack[size]] = values[i];
            }
            stack[size] = i;
            size++;
        }
        for (int value : answer) {
            out.append(value).append(' ');
        }
        System.out.print(out);
    }
}
