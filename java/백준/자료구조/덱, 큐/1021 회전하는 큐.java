// 원본: python/백준/자료구조/덱, 큐/1021 회전하는 큐.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        int moves = 0;
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 1; i <= n; i++) {
            queue.addLast(i);
        }
        for (int repeat1 = 0; repeat1 < m; repeat1++) {
            int target = scanner.nextInt();
            int index = 0;
            for (int value : queue) {
                if (value == target) {
                    break;
                }
                index++;
            }
            if (index <= queue.size() / 2) {
                while (queue.peekFirst() != target) {
                    queue.addLast(queue.removeFirst());
                    moves++;
                }
            } else {
                while (queue.peekFirst() != target) {
                    queue.addFirst(queue.removeLast());
                    moves++;
                }
            }
            queue.removeFirst();
        }
        out.append(moves);
        System.out.print(out);
    }
}
