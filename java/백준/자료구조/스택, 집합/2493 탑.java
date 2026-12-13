// 원본: python/백준/자료구조/스택, 집합/2493 탑.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] heights = new int[n];
        for (int inputIndex = 0; inputIndex < heights.length; inputIndex++) {
            heights[inputIndex] = scanner.nextInt();
        }
        int[] stack = new int[n];
        int size = 0;
        for (int i = 0; i < n; i++) {
            while (size > 0 && heights[stack[size - 1]] < heights[i]) {
                size--;
            }
            if (size == 0) {
                out.append(0).append(' ');
            } else {
                out.append(stack[size - 1] + 1).append(' ');
            }
            stack[size] = i;
            size++;
        }
        System.out.print(out);
    }
}
