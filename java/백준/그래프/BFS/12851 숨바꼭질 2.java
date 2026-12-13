// 원본: python/백준/그래프/BFS/12851 숨바꼭질 2.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
// 변환 참고: 빈 원본에 최단 시간과 최단 경로 개수를 함께 구하는 BFS를 구현했습니다.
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
        long[] ways = new long[limit + 1];
        Arrays.fill(distance, -1);
        distance[start] = 0;
        ways[start] = 1;
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(start);
        while (!queue.isEmpty()) {
            int node = queue.remove();
            for (int next : new int[] {node - 1, node + 1, node * 2}) {
                if (next >= 0 && next <= limit) {
                    if (distance[next] == -1) {
                        distance[next] = distance[node] + 1;
                        ways[next] = ways[node];
                        queue.add(next);
                    } else if (distance[next] == distance[node] + 1) {
                        ways[next] += ways[node];
                    }
                }
            }
        }
        out.append(distance[target]);
        out.append('\n').append(ways[target]);
        System.out.print(out);
    }
}
