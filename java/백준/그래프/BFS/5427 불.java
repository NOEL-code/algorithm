// 원본: python/백준/그래프/BFS/5427 불.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int tests = scanner.nextInt();
        for (int repeat1 = 0; repeat1 < tests; repeat1++) {
            int cols = scanner.nextInt();
            int rows = scanner.nextInt();
            char[][] board = new char[rows][];
            int[][] fire = new int[rows][cols];
            int[][] distance = new int[rows][cols];
            Deque<Integer> flames = new ArrayDeque<>();
            Deque<Integer> person = new ArrayDeque<>();
            for (int r = 0; r < rows; r++) {
                board[r] = scanner.next().toCharArray();
                Arrays.fill(fire[r], Integer.MAX_VALUE);
                Arrays.fill(distance[r], -1);
                for (int c = 0; c < cols; c++) {
                    if (board[r][c] == '*') {
                        fire[r][c] = 0;
                        flames.add(r * cols + c);
                    }
                    if (board[r][c] == '@') {
                        distance[r][c] = 0;
                        person.add(r * cols + c);
                    }
                }
            }
            while (!flames.isEmpty()) {
                int pos = flames.remove();
                int r = pos / cols;
                int c = pos % cols;
                for (int d = 0; d < 4; d++) {
                    int nr = r + dr[d];
                    int nc = c + dc[d];
                    if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && board[nr][nc] != '#'
                        && fire[nr][nc] == Integer.MAX_VALUE) {
                        fire[nr][nc] = fire[r][c] + 1;
                        flames.add(nr * cols + nc);
                    }
                }
            }
            int escaped = -1;
        escape:
            while (!person.isEmpty()) {
                int pos = person.remove();
                int r = pos / cols;
                int c = pos % cols;
                for (int d = 0; d < 4; d++) {
                    int nr = r + dr[d];
                    int nc = c + dc[d];
                    int time = distance[r][c] + 1;
                    if (nr < 0 || nr >= rows || nc < 0 || nc >= cols) {
                        escaped = time;
                        break escape;
                    }
                    if (board[nr][nc] != '#' && distance[nr][nc] == -1 && time < fire[nr][nc]) {
                        distance[nr][nc] = time;
                        person.add(nr * cols + nc);
                    }
                }
            }
            if (escaped == -1) {
                out.append("IMPOSSIBLE").append('\n');
            } else {
                out.append(Integer.toString(escaped)).append('\n');
            }
        }
        System.out.print(out);
    }

    static int[] dr = {1, -1, 0, 0};
    static int[] dc = {0, 0, 1, -1};
}
