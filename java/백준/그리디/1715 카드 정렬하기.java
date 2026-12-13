// 원본: python/백준/그리디/1715 카드 정렬하기.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.PriorityQueue;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        PriorityQueue<Long> cards = new PriorityQueue<>();
        for (int i = 0; i < n; i++) {
            cards.offer(scanner.nextLong());
        }
        long cost = 0;
        while (cards.size() > 1) {
            long merged = cards.poll() + cards.poll();
            cost += merged;
            cards.offer(merged);
        }
        out.append(cost);
        System.out.print(out);
    }
}
