// 원본: python/백준/그래프/BFS/21736 헌내기는 친구가 필요해.py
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
        Deque<Integer> queue = new ArrayDeque<>();
        for (int r = 0; r < n; r++) {
            board[r] = scanner.next().toCharArray();
            for (int c = 0; c < m; c++) {
                if (board[r][c] == 'I') {
                    queue.add(r * m + c);
                    board[r][c] = 'X';
                }
            }
        }
        int count = 0;
        while (!queue.isEmpty()) {
            int pos = queue.remove();
            int r = pos / m;
            int c = pos % m;
            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d];
                int nc = c + dc[d];
                if (nr >= 0 && nr < n && nc >= 0 && nc < m && board[nr][nc] != 'X') {
                    if (board[nr][nc] == 'P') {
                        count++;
                    }
                    board[nr][nc] = 'X';
                    queue.add(nr * m + nc);
                }
            }
        }
        if (count == 0) {
            out.append("TT");
        } else {
            out.append(Integer.toString(count));
        }
        System.out.print(out);
    }

    static int[] dr = {1, -1, 0, 0};
    static int[] dc = {0, 0, 1, -1};
}
