// 원본: python/백준/자료구조/힙/11279 최대 힙.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        PriorityQueue<Integer> heap = new PriorityQueue<>(Comparator.reverseOrder());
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
}
