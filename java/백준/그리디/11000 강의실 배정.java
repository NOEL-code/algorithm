// 원본: python/백준/그리디/11000 강의실 배정.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[][] lectures = new int[n][2];
        for (int inputRow = 0; inputRow < lectures.length; inputRow++) {
            for (int inputCol = 0; inputCol < lectures[inputRow].length; inputCol++) {
                lectures[inputRow][inputCol] = scanner.nextInt();
            }
        }
        Arrays.sort(lectures, new ValueComparator());
        PriorityQueue<Integer> ends = new PriorityQueue<>();
        for (int[] lecture : lectures) {
            if (!ends.isEmpty() && ends.peek() <= lecture[0]) {
                ends.poll();
            }
            ends.offer(lecture[1]);
        }
        out.append(ends.size());
        System.out.print(out);
    }

    // 정렬 기준: compare가 음수이면 first를 앞에 놓습니다.
    static class ValueComparator implements Comparator<int[]> {
        @Override
        public int compare(int[] first, int[] second) {
            return Integer.compare(first[0], second[0]);
        }
    }
}
