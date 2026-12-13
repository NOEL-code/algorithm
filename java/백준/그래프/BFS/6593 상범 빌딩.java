// 원본: python/백준/그래프/BFS/6593 상범 빌딩.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int[] dz = {1, -1, 0, 0, 0, 0};
        int[] dr = {0, 0, 1, -1, 0, 0};
        int[] dc = {0, 0, 0, 0, 1, -1};
        while (true) {
            int layers = scanner.nextInt();
            int rows = scanner.nextInt();
            int cols = scanner.nextInt();
            if (layers == 0 && rows == 0 && cols == 0) {
                break;
            }
            char[][][] board = new char[layers][rows][];
            int[] distance = new int[layers * rows * cols];
            Arrays.fill(distance, -1);
            Deque<Integer> queue = new ArrayDeque<>();
            int answer = -1;
            for (int z = 0; z < layers; z++) {
                for (int r = 0; r < rows; r++) {
                    board[z][r] = scanner.next().toCharArray();
                    for (int c = 0; c < cols; c++) {
                        if (board[z][r][c] == 'S') {
                            int pos = (z * rows + r) * cols + c;
                            queue.add(pos);
                            distance[pos] = 0;
                        }
                    }
                }
            }
            while (!queue.isEmpty()) {
                int pos = queue.remove();
                int z = pos / (rows * cols);
                int r = pos / cols % rows;
                int c = pos % cols;
                if (board[z][r][c] == 'E') {
                    answer = distance[pos];
                    break;
                }
                for (int d = 0; d < 6; d++) {
                    int nz = z + dz[d];
                    int nr = r + dr[d];
                    int nc = c + dc[d];
                    if (nz < 0 || nz >= layers || nr < 0 || nr >= rows || nc < 0 || nc >= cols
                        || board[nz][nr][nc] == '#') {
                        continue;
                    }
                    int next = (nz * rows + nr) * cols + nc;
                    if (distance[next] == -1) {
                        distance[next] = distance[pos] + 1;
                        queue.add(next);
                    }
                }
            }
            if (answer == -1) {
                out.append("Trapped!\n");
            } else {
                out.append("Escaped in ").append(answer).append(" minute(s).\n");
            }
        }
        System.out.print(out);
    }
}
