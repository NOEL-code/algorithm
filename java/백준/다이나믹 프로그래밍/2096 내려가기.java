// 원본: python/백준/다이나믹 프로그래밍/2096 내려가기.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] max = new int[3];
        int[] min = new int[3];
        for (int repeat1 = 0; repeat1 < n; repeat1++) {
            int[] row = new int[3];
            for (int inputIndex = 0; inputIndex < row.length; inputIndex++) {
                row[inputIndex] = scanner.nextInt();
            }
            int[] nextMax = new int[3];
            int[] nextMin = new int[3];
            for (int col = 0; col < 3; col++) {
                nextMin[col] = Integer.MAX_VALUE;
                for (int prev = Math.max(0, col - 1); prev <= Math.min(2, col + 1); prev++) {
                    nextMax[col] = Math.max(nextMax[col], max[prev] + row[col]);
                    nextMin[col] = Math.min(nextMin[col], min[prev] + row[col]);
                }
            }
            max = nextMax;
            min = nextMin;
        }
        int maxMaximum = max[0];
        for (int index = 0; index < max.length; index++) {
            if (max[index] > maxMaximum) {
                maxMaximum = max[index];
            }
        }
        int minMinimum = min[0];
        for (int index = 0; index < min.length; index++) {
            if (min[index] < minMinimum) {
                minMinimum = min[index];
            }
        }
        out.append(maxMaximum).append(' ').append(minMinimum);
        System.out.print(out);
    }
}
