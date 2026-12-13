// 원본: python/백준/정렬/11651 좌표 정렬하기 2.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int[][] points = new int[scanner.nextInt()][2];
        for (int inputRow = 0; inputRow < points.length; inputRow++) {
            for (int inputCol = 0; inputCol < points[inputRow].length; inputCol++) {
                points[inputRow][inputCol] = scanner.nextInt();
            }
        }
        Arrays.sort(points, new PairComparator());
        for (int[] point : points) {
            out.append(point[0]).append(' ').append(point[1]).append('\n');
        }
        System.out.print(out);
    }

    // 정렬 기준: compare가 음수이면 first를 앞에 놓습니다.
    static class PairComparator implements Comparator<int[]> {
        @Override
        public int compare(int[] first, int[] second) {
            if (first[1] != second[1]) {
                return Integer.compare(first[1], second[1]);
            }
            return Integer.compare(first[0], second[0]);
        }
    }
}
