// 원본: python/백준/그래프/BFS/16236 아기 상어.py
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
        int[][] board = new int[n][n];
        for (int inputRow = 0; inputRow < board.length; inputRow++) {
            for (int inputCol = 0; inputCol < board[inputRow].length; inputCol++) {
                board[inputRow][inputCol] = scanner.nextInt();
            }
        }
        int sharkRow = 0;
        int sharkCol = 0;
        int size = 2;
        int eaten = 0;
        int time = 0;
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (board[r][c] == 9) {
                    sharkRow = r;
                    sharkCol = c;
                    board[r][c] = 0;
                }
            }
        }
        while (true) {
            int[][] distance = new int[n][n];
            for (int[] row : distance) {
                Arrays.fill(row, -1);
            }
            Deque<Integer> queue = new ArrayDeque<>();
            queue.add(sharkRow * n + sharkCol);
            distance[sharkRow][sharkCol] = 0;
            int bestDistance = Integer.MAX_VALUE;
            int bestRow = n;
            int bestCol = n;
            while (!queue.isEmpty()) {
                int pos = queue.remove();
                int r = pos / n;
                int c = pos % n;
                if (distance[r][c] > bestDistance) {
                    break;
                }
                if (board[r][c] > 0 && board[r][c] < size) {
                    if (r < bestRow || (r == bestRow && c < bestCol)) {
                        bestRow = r;
                        bestCol = c;
                        bestDistance = distance[r][c];
                    }
                    continue;
                }
                for (int d = 0; d < 4; d++) {
                    int nr = r + dr[d];
                    int nc = c + dc[d];
                    if (nr >= 0 && nr < n && nc >= 0 && nc < n && board[nr][nc] <= size
                        && distance[nr][nc] == -1) {
                        distance[nr][nc] = distance[r][c] + 1;
                        queue.add(nr * n + nc);
                    }
                }
            }
            if (bestRow == n) {
                break;
            }
            time += bestDistance;
            sharkRow = bestRow;
            sharkCol = bestCol;
            board[bestRow][bestCol] = 0;
            eaten++;
            if (eaten == size) {
                size++;
                eaten = 0;
            }
        }
        out.append(time);
        System.out.print(out);
    }

    static int[] dr = {1, -1, 0, 0};
    static int[] dc = {0, 0, 1, -1};
}
