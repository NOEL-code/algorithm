// 원본: python/백준/그래프/BFS/16928 뱀과 사다리 게임.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int ladders = scanner.nextInt();
        int snakes = scanner.nextInt();
        int[] jump = new int[101];
        int[] distance = new int[101];
        Arrays.fill(distance, -1);
        for (int i = 0; i < ladders + snakes; i++) {
            jump[scanner.nextInt()] = scanner.nextInt();
        }
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(1);
        distance[1] = 0;
        while (!queue.isEmpty()) {
            int node = queue.remove();
            for (int dice = 1; dice <= 6 && node + dice <= 100; dice++) {
                int next = node + dice;
                if (jump[next] != 0) {
                    next = jump[next];
                }
                if (distance[next] == -1) {
                    distance[next] = distance[node] + 1;
                    queue.add(next);
                }
            }
        }
        out.append(distance[100]);
        System.out.print(out);
    }
}
