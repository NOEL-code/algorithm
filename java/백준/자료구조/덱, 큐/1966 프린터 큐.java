// 원본: python/백준/자료구조/덱, 큐/1966 프린터 큐.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int tests = scanner.nextInt();
        for (int repeat1 = 0; repeat1 < tests; repeat1++) {
            int n = scanner.nextInt();
            int target = scanner.nextInt();
            int[] priority = new int[n];
            for (int inputIndex = 0; inputIndex < priority.length; inputIndex++) {
                priority[inputIndex] = scanner.nextInt();
            }
            int[] counts = new int[10];
            Deque<Integer> queue = new ArrayDeque<>();
            for (int i = 0; i < n; i++) {
                queue.addLast(i);
                counts[priority[i]]++;
            }
            int printed = 0;
            int highest = 9;
            while (!queue.isEmpty()) {
                while (counts[highest] == 0) {
                    highest--;
                }
                int index = queue.removeFirst();
                if (priority[index] != highest) {
                    queue.addLast(index);
                } else {
                    counts[highest]--;
                    printed++;
                    if (index == target) {
                        out.append(printed).append('\n');
                        break;
                    }
                }
            }
        }
        System.out.print(out);
    }
}
