// 원본: python/백준/그래프/BFS/14502 연구소.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        n = scanner.nextInt();
        m = scanner.nextInt();
        board = new int[n][m];
        for (int inputRow = 0; inputRow < board.length; inputRow++) {
            for (int inputCol = 0; inputCol < board[inputRow].length; inputCol++) {
                board[inputRow][inputCol] = scanner.nextInt();
            }
        }
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < m; c++) {
                if (board[r][c] == 0) {
                    empty.add(r * m + c);
                }
            }
        }
        placeWalls(0, 0);
        out.append(answer);
        System.out.print(out);
    }

    static int[] dr = {1, -1, 0, 0};
    static int[] dc = {0, 0, 1, -1};

    static int n;
    static int m;
    static int answer;
    static int[][] board;
    static List<Integer> empty = new ArrayList<>();
    static void placeWalls(int depth, int start) {
        if (depth == 3) {
            int[][] copy = new int[n][];
            Deque<Integer> queue = new ArrayDeque<>();
            for (int r = 0; r < n; r++) {
                copy[r] = board[r].clone();
                for (int c = 0; c < m; c++) {
                    if (copy[r][c] == 2) {
                        queue.add(r * m + c);
                    }
                }
            }
            while (!queue.isEmpty()) {
                int pos = queue.remove();
                int r = pos / m;
                int c = pos % m;
                for (int d = 0; d < 4; d++) {
                    int nr = r + dr[d];
                    int nc = c + dc[d];
                    if (nr >= 0 && nr < n && nc >= 0 && nc < m && copy[nr][nc] == 0) {
                        copy[nr][nc] = 2;
                        queue.add(nr * m + nc);
                    }
                }
            }
            int safe = 0;
            for (int[] row : copy) {
                for (int value : row) {
                    if (value == 0) {
                        safe++;
                    }
                }
            }
            answer = Math.max(answer, safe);
            return;
        }
        for (int i = start; i <= empty.size() - (3 - depth); i++) {
            int pos = empty.get(i);
            board[pos / m][pos % m] = 1;
            placeWalls(depth + 1, i + 1);
            board[pos / m][pos % m] = 0;
        }
    }
}
