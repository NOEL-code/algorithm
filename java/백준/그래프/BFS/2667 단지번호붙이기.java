// 원본: python/백준/그래프/BFS/2667 단지번호붙이기.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
// 변환 참고: 원본에서 줄바꿈 문자를 정수로 변환하던 입력 오류를 수정했습니다.
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[][] board = new int[n][n];
        for (int r = 0; r < n; r++) {
            String line = scanner.next();
            for (int c = 0; c < n; c++) {
                board[r][c] = line.charAt(c) - '0';
            }
        }
        List<Integer> sizes = new ArrayList<>();
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (board[r][c] == 1) {
                    sizes.add(flood(board, r, c));
                }
            }
        }
        Collections.sort(sizes);
        out.append(sizes.size()).append('\n');
        for (int size : sizes) {
            out.append(size).append('\n');
        }
        System.out.print(out);
    }

    static int[] dr = {1, -1, 0, 0};
    static int[] dc = {0, 0, 1, -1};

    static int flood(int[][] board, int startRow, int startCol) {
        int rows = board.length;
        int cols = board[0].length;
        int count = 0;
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(startRow * cols + startCol);
        board[startRow][startCol] = 0;
        while (!queue.isEmpty()) {
            int pos = queue.remove();
            int r = pos / cols;
            int c = pos % cols;
            count++;
            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d];
                int nc = c + dc[d];
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && board[nr][nc] == 1) {
                    board[nr][nc] = 0;
                    queue.add(nr * cols + nc);
                }
            }
        }
        return count;
    }
}
