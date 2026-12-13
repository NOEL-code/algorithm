// 원본: python/백준/그래프/BFS/9205 맥주 마시면서 걸어가기.py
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
            int n = scanner.nextInt() + 2;
            int[][] points = new int[n][2];
            for (int inputRow = 0; inputRow < points.length; inputRow++) {
                for (int inputCol = 0; inputCol < points[inputRow].length; inputCol++) {
                    points[inputRow][inputCol] = scanner.nextInt();
                }
            }
            boolean[] visited = new boolean[n];
            visited[0] = true;
            Deque<Integer> queue = new ArrayDeque<>();
            queue.add(0);
            while (!queue.isEmpty()) {
                int node = queue.remove();
                for (int next = 0; next < n; next++) {
                    if (!visited[next]
                        && Math.abs(points[node][0] - points[next][0])
                                + Math.abs(points[node][1] - points[next][1])
                            <= 1000) {
                        visited[next] = true;
                        queue.add(next);
                    }
                }
            }
            if (visited[n - 1]) {
                out.append("happy").append('\n');
            } else {
                out.append("sad").append('\n');
            }
        }
        System.out.print(out);
    }
}
