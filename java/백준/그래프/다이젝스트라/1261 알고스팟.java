// 원본: python/백준/그래프/다이젝스트라/1261 알고스팟.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int cols = scanner.nextInt();
        int rows = scanner.nextInt();
        char[][] board = new char[rows][];
        for (int r = 0; r < rows; r++) {
            board[r] = scanner.next().toCharArray();
        }
        int[][] distance = new int[rows][cols];
        for (int[] row : distance) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        distance[0][0] = 0;
        Deque<int[]> queue = new ArrayDeque<>();
        queue.add(new int[] {0, 0});
        int[] dr = {1, -1, 0, 0};
        int[] dc = {0, 0, 1, -1};
        while (!queue.isEmpty()) {
            int[] pos = queue.removeFirst();
            int r = pos[0];
            int c = pos[1];
            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d];
                int nc = c + dc[d];
                if (nr < 0 || nr >= rows || nc < 0 || nc >= cols) {
                    continue;
                }
                int cost = board[nr][nc] - '0';
                if (distance[r][c] + cost < distance[nr][nc]) {
                    distance[nr][nc] = distance[r][c] + cost;
                    if (cost == 0) {
                        queue.addFirst(new int[] {nr, nc});
                    } else {
                        queue.addLast(new int[] {nr, nc});
                    }
                }
            }
        }
        out.append(distance[rows - 1][cols - 1]);
        System.out.print(out);
    }
}
