// 원본: python/백준/그래프/BFS/2589 보물섬.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayDeque;
import java.util.Arrays;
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
        int answer = 0;
        for (int sr = 0; sr < n; sr++) {
            for (int sc = 0; sc < m; sc++) {
                if (board[sr][sc] == 'L') {
                    int[][] distance = new int[n][m];
                    for (int[] row : distance) {
                        Arrays.fill(row, -1);
                    }
                    Deque<Integer> queue = new ArrayDeque<>();
                    queue.add(sr * m + sc);
                    distance[sr][sc] = 0;
                    while (!queue.isEmpty()) {
                        int pos = queue.remove();
                        int r = pos / m;
                        int c = pos % m;
                        answer = Math.max(answer, distance[r][c]);
                        for (int d = 0; d < 4; d++) {
                            int nr = r + dr[d];
                            int nc = c + dc[d];
                            if (nr >= 0 && nr < n && nc >= 0 && nc < m && board[nr][nc] == 'L'
                                && distance[nr][nc] == -1) {
                                distance[nr][nc] = distance[r][c] + 1;
                                queue.add(nr * m + nc);
                            }
                        }
                    }
                }
            }
        }
        out.append(answer);
        System.out.print(out);
    }

    static int[] dr = {1, -1, 0, 0};
    static int[] dc = {0, 0, 1, -1};
}
