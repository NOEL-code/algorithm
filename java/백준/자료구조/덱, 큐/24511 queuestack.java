// 원본: python/백준/자료구조/덱, 큐/24511 queuestack.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] types = new int[n];
        for (int inputIndex = 0; inputIndex < types.length; inputIndex++) {
            types[inputIndex] = scanner.nextInt();
        }
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            int value = scanner.nextInt();
            if (types[i] == 0) {
                queue.addLast(value);
            }
        }
        int m = scanner.nextInt();
        for (int repeat1 = 0; repeat1 < m; repeat1++) {
            queue.addFirst(scanner.nextInt());
            out.append(queue.removeLast()).append(' ');
        }
        System.out.print(out);
    }
}
