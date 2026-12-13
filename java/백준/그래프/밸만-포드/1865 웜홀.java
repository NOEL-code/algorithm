// 원본: python/백준/그래프/밸만-포드/1865 웜홀.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int tests = scanner.nextInt();
        for (int repeat1 = 0; repeat1 < tests; repeat1++) {
            int n = scanner.nextInt();
            int roads = scanner.nextInt();
            int holes = scanner.nextInt();
            List<int[]> edges = new ArrayList<>();
            for (int repeat2 = 0; repeat2 < roads; repeat2++) {
                int a = scanner.nextInt();
                int b = scanner.nextInt();
                int cost = scanner.nextInt();
                edges.add(new int[] {a, b, cost});
                edges.add(new int[] {b, a, cost});
            }
            for (int repeat3 = 0; repeat3 < holes; repeat3++) {
                edges.add(new int[] {scanner.nextInt(), scanner.nextInt(), -scanner.nextInt()});
            }
            long[] distance = new long[n + 1];
            boolean cycle = false;
            for (int turn = 1; turn <= n; turn++) {
                boolean changed = false;
                for (int[] edge : edges) {
                    if (distance[edge[1]] > distance[edge[0]] + edge[2]) {
                        distance[edge[1]] = distance[edge[0]] + edge[2];
                        changed = true;
                        if (turn == n) {
                            cycle = true;
                        }
                    }
                }
                if (!changed) {
                    break;
                }
            }
            if (cycle) {
                out.append("YES").append('\n');
            } else {
                out.append("NO").append('\n');
            }
        }
        System.out.print(out);
    }
}
