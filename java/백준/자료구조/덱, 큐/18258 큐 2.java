// 원본: python/백준/자료구조/덱, 큐/18258 큐 2.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        Deque<Integer> queue = new ArrayDeque<>();
        for (int repeat1 = 0; repeat1 < n; repeat1++) {
            String command = scanner.next();
            switch (command) {
                case "push":
                    queue.addLast(scanner.nextInt());
                    break;
                case "pop":
                    if (queue.isEmpty()) {
                        out.append(-1).append('\n');
                    } else {
                        out.append(queue.removeFirst()).append('\n');
                    }
                    break;
                case "size":
                    out.append(queue.size()).append('\n');
                    break;
                case "empty":
                    if (queue.isEmpty()) {
                        out.append(1).append('\n');
                    } else {
                        out.append(0).append('\n');
                    }
                    break;
                case "front":
                    if (queue.isEmpty()) {
                        out.append(-1).append('\n');
                    } else {
                        out.append(queue.peekFirst()).append('\n');
                    }
                    break;
                case "back":
                    if (queue.isEmpty()) {
                        out.append(-1).append('\n');
                    } else {
                        out.append(queue.peekLast()).append('\n');
                    }
                    break;
            }
        }
        System.out.print(out);
    }
}
