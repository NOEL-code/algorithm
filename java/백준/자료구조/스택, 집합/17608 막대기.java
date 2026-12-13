// 원본: python/백준/자료구조/스택, 집합/17608 막대기.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int inputLength1 = scanner.nextInt();
        int[] heights = new int[inputLength1];
        for (int inputIndex = 0; inputIndex < heights.length; inputIndex++) {
            heights[inputIndex] = scanner.nextInt();
        }
        int tallest = 0;
        int count = 0;
        for (int i = heights.length - 1; i >= 0; i--) {
            if (heights[i] > tallest) {
                count++;
                tallest = heights[i];
            }
        }
        out.append(count);
        System.out.print(out);
    }
}
