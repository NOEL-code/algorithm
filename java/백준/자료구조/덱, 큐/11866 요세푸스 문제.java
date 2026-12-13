// 원본: python/백준/자료구조/덱, 큐/11866 요세푸스 문제.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int k = scanner.nextInt();
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 1; i <= n; i++) {
            queue.addLast(i);
        }
        out.append('<');
        while (!queue.isEmpty()) {
            int rotations = (k - 1) % queue.size();
            for (int repeat1 = 0; repeat1 < rotations; repeat1++) {
                queue.addLast(queue.removeFirst());
            }
            out.append(queue.removeFirst());
            if (!queue.isEmpty()) {
                out.append(", ");
            }
        }
        out.append('>');
        System.out.print(out);
    }
}
