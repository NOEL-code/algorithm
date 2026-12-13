// 원본: python/백준/그래프/BFS/2178 미로 탐색.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        char[][] board = new char[n][];
        for (int r = 0; r < n; r++) {
            board[r] = scanner.next().toCharArray();
        }
        int[][] distance = new int[n][m];
        distance[0][0] = 1;
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(0);
        while (!queue.isEmpty()) {
            int pos = queue.remove();
            int r = pos / m;
            int c = pos % m;
            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d];
                int nc = c + dc[d];
                if (nr >= 0 && nr < n && nc >= 0 && nc < m && board[nr][nc] == '1'
                    && distance[nr][nc] == 0) {
                    distance[nr][nc] = distance[r][c] + 1;
                    queue.add(nr * m + nc);
                }
            }
        }
        out.append(distance[n - 1][m - 1]);
        System.out.print(out);
    }

    static int[] dr = {1, -1, 0, 0};
    static int[] dc = {0, 0, 1, -1};
}
