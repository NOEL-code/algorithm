// 원본: python/백준/그래프/BFS/17836 공주님을 구해라.py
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
        int limit = scanner.nextInt();
        int[][] board = new int[n][m];
        for (int inputRow = 0; inputRow < board.length; inputRow++) {
            for (int inputCol = 0; inputCol < board[inputRow].length; inputCol++) {
                board[inputRow][inputCol] = scanner.nextInt();
            }
        }
        int[] distance = new int[n * m * 2];
        Arrays.fill(distance, -1);
        Deque<Integer> queue = new ArrayDeque<>();
        int start;
        if (board[0][0] == 2) {
            start = 1;
        } else {
            start = 0;
        }
        distance[start] = 0;
        queue.add(start);
        int answer = -1;
        while (!queue.isEmpty()) {
            int state = queue.remove();
            int pos = state / 2;
            int sword = state % 2;
            int r = pos / m;
            int c = pos % m;
            if (r == n - 1 && c == m - 1) {
                answer = distance[state];
                break;
            }
            if (distance[state] == limit) {
                continue;
            }
            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d];
                int nc = c + dc[d];
                if (nr < 0 || nr >= n || nc < 0 || nc >= m || (sword == 0 && board[nr][nc] == 1)) {
                    continue;
                }
                int nextSword;
                if (sword == 1 || board[nr][nc] == 2) {
                    nextSword = 1;
                } else {
                    nextSword = 0;
                }
                int next = (nr * m + nc) * 2 + nextSword;
                if (distance[next] == -1) {
                    distance[next] = distance[state] + 1;
                    queue.add(next);
                }
            }
        }
        if (answer == -1) {
            out.append("Fail");
        } else {
            out.append(Integer.toString(answer));
        }
        System.out.print(out);
    }

    static int[] dr = {1, -1, 0, 0};
    static int[] dc = {0, 0, 1, -1};
}
