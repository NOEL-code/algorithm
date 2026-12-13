// 원본: python/백준/그리디/1931 회의실 배정.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int[][] meetings = new int[scanner.nextInt()][2];
        for (int inputRow = 0; inputRow < meetings.length; inputRow++) {
            for (int inputCol = 0; inputCol < meetings[inputRow].length; inputCol++) {
                meetings[inputRow][inputCol] = scanner.nextInt();
            }
        }
        Arrays.sort(meetings, new PairComparator());
        int end = 0;
        int count = 0;
        for (int[] meeting : meetings) {
            if (meeting[0] >= end) {
                count++;
                end = meeting[1];
            }
        }
        out.append(count);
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
