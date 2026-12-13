// 원본: python/백준/그래프/BFS/9019 DSLR.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int tests = scanner.nextInt();
        char[] commands = {'D', 'S', 'L', 'R'};
        for (int repeat1 = 0; repeat1 < tests; repeat1++) {
            int start = scanner.nextInt();
            int target = scanner.nextInt();
            int[] previous = new int[10000];
            char[] operation = new char[10000];
            Arrays.fill(previous, -1);
            previous[start] = start;
            Deque<Integer> queue = new ArrayDeque<>();
            queue.add(start);
            while (!queue.isEmpty() && previous[target] == -1) {
                int value = queue.remove();
                int[] next = {value * 2 % 10000, (value + 9999) % 10000,
                    value % 1000 * 10 + value / 1000, value % 10 * 1000 + value / 10};
                for (int i = 0; i < 4; i++) {
                    if (previous[next[i]] == -1) {
                        previous[next[i]] = value;
                        operation[next[i]] = commands[i];
                        queue.add(next[i]);
                    }
                }
            }
            StringBuilder path = new StringBuilder();
            for (int node = target; node != start; node = previous[node]) {
                path.append(operation[node]);
            }
            out.append(path.reverse()).append('\n');
        }
        System.out.print(out);
    }
}
