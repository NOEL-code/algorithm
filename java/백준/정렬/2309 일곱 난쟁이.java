// 원본: python/백준/정렬/2309 일곱 난쟁이.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int[] heights = new int[9];
        for (int inputIndex = 0; inputIndex < heights.length; inputIndex++) {
            heights[inputIndex] = scanner.nextInt();
        }
        Arrays.sort(heights);
        int sum = 0;
        for (int index = 0; index < heights.length; index++) {
            sum += heights[index];
        }
    search:
        for (int i = 0; i < 9; i++) {
            for (int j = i + 1; j < 9; j++) {
                if (sum - heights[i] - heights[j] == 100) {
                    for (int k = 0; k < 9; k++) {
                        if (k != i && k != j) {
                            out.append(heights[k]).append('\n');
                        }
                    }
                    break search;
                }
            }
        }
        System.out.print(out);
    }
}
