// 원본: python/백준/자료구조/덱, 큐/28279 덱 2.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        Deque<Integer> deque = new ArrayDeque<>();
        for (int repeat1 = 0; repeat1 < n; repeat1++) {
            switch (scanner.nextInt()) {
                case 1:
                    deque.addFirst(scanner.nextInt());
                    break;
                case 2:
                    deque.addLast(scanner.nextInt());
                    break;
                case 3:
                    if (deque.isEmpty()) {
                        out.append(-1).append('\n');
                    } else {
                        out.append(deque.removeFirst()).append('\n');
                    }
                    break;
                case 4:
                    if (deque.isEmpty()) {
                        out.append(-1).append('\n');
                    } else {
                        out.append(deque.removeLast()).append('\n');
                    }
                    break;
                case 5:
                    out.append(deque.size()).append('\n');
                    break;
                case 6:
                    if (deque.isEmpty()) {
                        out.append(1).append('\n');
                    } else {
                        out.append(0).append('\n');
                    }
                    break;
                case 7:
                    if (deque.isEmpty()) {
                        out.append(-1).append('\n');
                    } else {
                        out.append(deque.peekFirst()).append('\n');
                    }
                    break;
                case 8:
                    if (deque.isEmpty()) {
                        out.append(-1).append('\n');
                    } else {
                        out.append(deque.peekLast()).append('\n');
                    }
                    break;
            }
        }
        System.out.print(out);
    }
}
