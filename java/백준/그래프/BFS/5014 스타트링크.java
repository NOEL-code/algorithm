// 원본: python/백준/그래프/BFS/5014 스타트링크.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int floors = scanner.nextInt();
        int start = scanner.nextInt();
        int goal = scanner.nextInt();
        int up = scanner.nextInt();
        int down = scanner.nextInt();
        int[] distance = new int[floors + 1];
        Arrays.fill(distance, -1);
        distance[start] = 0;
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(start);
        while (!queue.isEmpty()) {
            int node = queue.remove();
            for (int next : new int[] {node + up, node - down}) {
                if (next >= 1 && next <= floors && distance[next] == -1) {
                    distance[next] = distance[node] + 1;
                    queue.add(next);
                }
            }
        }
        if (distance[goal] == -1) {
            out.append("use the stairs");
        } else {
            out.append(Integer.toString(distance[goal]));
        }
        System.out.print(out);
    }
}
