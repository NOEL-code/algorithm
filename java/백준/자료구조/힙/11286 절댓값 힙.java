// 원본: python/백준/자료구조/힙/11286 절댓값 힙.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        PriorityQueue<Integer> heap = new PriorityQueue<>(new AbsoluteValueComparator());
        for (int repeat1 = 0; repeat1 < n; repeat1++) {
            int value = scanner.nextInt();
            if (value != 0) {
                heap.offer(value);
            } else {
                if (heap.isEmpty()) {
                    out.append(0).append('\n');
                } else {
                    out.append(heap.poll()).append('\n');
                }
            }
        }
        System.out.print(out);
    }

    // 정렬 기준: compare가 음수이면 first를 앞에 놓습니다.
    static class AbsoluteValueComparator implements Comparator<Integer> {
        @Override
        public int compare(Integer first, Integer second) {
            long firstAbsolute = Math.abs((long) first);
            long secondAbsolute = Math.abs((long) second);
            if (firstAbsolute != secondAbsolute) {
                return Long.compare(firstAbsolute, secondAbsolute);
            }
            return Integer.compare(first, second);
        }
    }
}
