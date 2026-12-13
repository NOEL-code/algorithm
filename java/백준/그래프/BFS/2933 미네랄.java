// 원본: python/백준/그래프/BFS/2933 미네랄.py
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
        rows = scanner.nextInt();
        cols = scanner.nextInt();
        board = new char[rows][];
        for (int r = 0; r < rows; r++) {
            board[r] = scanner.next().toCharArray();
        }
        int throwsCount = scanner.nextInt();
        for (int turn = 0; turn < throwsCount; turn++) {
            int row = rows - scanner.nextInt();
            for (int i = 0; i < cols; i++) {
                int col;
                if (turn % 2 == 0) {
                    col = i;
                } else {
                    col = cols - 1 - i;
                }
                if (board[row][col] == 'x') {
                    board[row][col] = '.';
                    break;
                }
            }
            settle();
        }
        for (char[] row : board) {
            out.append(row).append('\n');
        }
        System.out.print(out);
    }

    static int[] dr = {1, -1, 0, 0};
    static int[] dc = {0, 0, 1, -1};

    static int rows;
    static int cols;
    static char[][] board;
    static void settle() {
        boolean[][] grounded = new boolean[rows][cols];
        Deque<Integer> queue = new ArrayDeque<>();
        for (int c = 0; c < cols; c++) {
            if (board[rows - 1][c] == 'x') {
                grounded[rows - 1][c] = true;
                queue.add((rows - 1) * cols + c);
            }
        }
        while (!queue.isEmpty()) {
            int pos = queue.remove();
            int r = pos / cols;
            int c = pos % cols;
            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d];
                int nc = c + dc[d];
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && board[nr][nc] == 'x'
                    && !grounded[nr][nc]) {
                    grounded[nr][nc] = true;
                    queue.add(nr * cols + nc);
                }
            }
        }
        List<Integer> floating = new ArrayList<>();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (board[r][c] == 'x' && !grounded[r][c]) {
                    floating.add(r * cols + c);
                    board[r][c] = '.';
                }
            }
        }
        if (floating.isEmpty()) {
            return;
        }
        int fall = rows;
        for (int pos : floating) {
            int r = pos / cols;
            int c = pos % cols;
            int next = r + 1;
            while (next < rows && board[next][c] == '.') {
                next++;
            }
            fall = Math.min(fall, next - r - 1);
        }
        for (int pos : floating) {
            board[pos / cols + fall][pos % cols] = 'x';
        }
    }
}
