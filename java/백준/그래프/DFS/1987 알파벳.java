// 원본: python/백준/그래프/DFS/1987 알파벳.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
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
        walk(0, 0, 1 << (board[0][0] - 'A'), 1);
        out.append(answer);
        System.out.print(out);
    }

    static int rows;
    static int cols;
    static int answer;
    static char[][] board;
    static int[] dr = {1, -1, 0, 0};
    static int[] dc = {0, 0, 1, -1};
    static void walk(int r, int c, int mask, int length) {
        answer = Math.max(answer, length);
        if (answer == 26) {
            return;
        }
        for (int d = 0; d < 4; d++) {
            int nr = r + dr[d];
            int nc = c + dc[d];
            if (nr < 0 || nr >= rows || nc < 0 || nc >= cols) {
                continue;
            }
            int bit = 1 << (board[nr][nc] - 'A');
            if ((mask & bit) == 0) {
                walk(nr, nc, mask | bit, length + 1);
            }
        }
    }
}
