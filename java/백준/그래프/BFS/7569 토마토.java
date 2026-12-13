// 원본: python/백준/그래프/BFS/7569 토마토.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int cols = scanner.nextInt();
        int rows = scanner.nextInt();
        int layers = scanner.nextInt();
        int size = rows * cols * layers;
        int[] board = new int[size];
        int[] queue = new int[size];
        int head = 0;
        int tail = 0;
        int unripe = 0;
        for (int i = 0; i < size; i++) {
            board[i] = scanner.nextInt();
            if (board[i] == 1) {
                queue[tail] = i;
                tail++;
            } else if (board[i] == 0) {
                unripe++;
            }
        }
        int[] dz = {0, 0, 0, 0, 1, -1};
        int[] dr = {1, -1, 0, 0, 0, 0};
        int[] dc = {0, 0, 1, -1, 0, 0};
        int days = 0;
        while (head < tail) {
            int pos = queue[head];
            head++;
            int z = pos / (rows * cols);
            int r = pos / cols % rows;
            int c = pos % cols;
            for (int d = 0; d < 6; d++) {
                int nz = z + dz[d];
                int nr = r + dr[d];
                int nc = c + dc[d];
                if (nz < 0 || nz >= layers || nr < 0 || nr >= rows || nc < 0 || nc >= cols) {
                    continue;
                }
                int next = (nz * rows + nr) * cols + nc;
                if (board[next] == 0) {
                    board[next] = board[pos] + 1;
                    days = board[next] - 1;
                    unripe--;
                    queue[tail] = next;
                    tail++;
                }
            }
        }
        if (unripe > 0) {
            out.append(-1);
        } else {
            out.append(days);
        }
        System.out.print(out);
    }
}
