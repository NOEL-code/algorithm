// 원본: python/백준/그래프/밸만-포드/11657 타임머신.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        int[][] edges = new int[m][3];
        for (int inputRow = 0; inputRow < edges.length; inputRow++) {
            for (int inputCol = 0; inputCol < edges[inputRow].length; inputCol++) {
                edges[inputRow][inputCol] = scanner.nextInt();
            }
        }
        long inf = Long.MAX_VALUE / 4;
        long[] distance = new long[n + 1];
        Arrays.fill(distance, inf);
        distance[1] = 0;
        boolean cycle = false;
        for (int turn = 1; turn <= n; turn++) {
            boolean changed = false;
            for (int[] edge : edges) {
                if (distance[edge[0]] != inf && distance[edge[1]] > distance[edge[0]] + edge[2]) {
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
            out.append(-1);
        } else {
            for (int i = 2; i <= n; i++) {
                if (distance[i] == inf) {
                    out.append(-1).append('\n');
                } else {
                    out.append(distance[i]).append('\n');
                }
            }
        }
        System.out.print(out);
    }
}
