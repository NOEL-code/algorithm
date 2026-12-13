// 원본: python/백준/자료구조/덱, 큐/2161 카드1.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        Deque<Integer> cards = new ArrayDeque<>();
        for (int i = 1; i <= n; i++) {
            cards.addLast(i);
        }
        while (!cards.isEmpty()) {
            out.append(cards.removeFirst()).append(' ');
            if (!cards.isEmpty()) {
                cards.addLast(cards.removeFirst());
            }
        }
        System.out.print(out);
    }
}
