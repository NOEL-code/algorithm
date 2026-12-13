// 원본: python/백준/그래프/BFS/13549 숨바꼭질 3.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int start = scanner.nextInt();
        int target = scanner.nextInt();
        int limit = 100000;
        int[] distance = new int[limit + 1];
        Arrays.fill(distance, Integer.MAX_VALUE);
        distance[start] = 0;
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(start);
        while (!queue.isEmpty()) {
            int node = queue.removeFirst();
            int[] next = {node * 2, node - 1, node + 1};
            for (int i = 0; i < 3; i++) {
                int value = next[i];
                int cost;
                if (i == 0) {
                    cost = 0;
                } else {
                    cost = 1;
                }
                if (value >= 0 && value <= limit && distance[node] + cost < distance[value]) {
                    distance[value] = distance[node] + cost;
                    if (cost == 0) {
                        queue.addFirst(value);
                    } else {
                        queue.addLast(value);
                    }
                }
            }
        }
        out.append(distance[target]);
        System.out.print(out);
    }
}
