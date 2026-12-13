// 원본: python/백준/투포인터/1027 고층 건물.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
// 변환 참고: 미완성 원본에 기울기 비교 풀이를 구현했습니다. 교차 곱을 사용해 실수 오차를 피합니다.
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
        int[] visible = new int[n];
        for (int i = 0; i < n; i++) {
            long bestNumerator = 0;
            long bestDenominator = 1;
            boolean first = true;
            for (int j = i + 1; j < n; j++) {
                long numerator = (long) heights[j] - heights[i];
                long denominator = j - i;
                if (first || numerator * bestDenominator > bestNumerator * denominator) {
                    visible[i]++;
                    visible[j]++;
                    bestNumerator = numerator;
                    bestDenominator = denominator;
                    first = false;
                }
            }
        }
        int visibleMaximum = visible[0];
        for (int index = 0; index < visible.length; index++) {
            if (visible[index] > visibleMaximum) {
                visibleMaximum = visible[index];
            }
        }
        out.append(visibleMaximum);
        System.out.print(out);
    }
}
