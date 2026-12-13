// 원본: python/백준/구현/17144 미세먼지 안녕.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Python의 map(int, input().split())처럼 정수를 차례로 읽습니다.
        int rows = scanner.nextInt();
        int cols = scanner.nextInt();
        int seconds = scanner.nextInt();

        // 1. 방의 미세먼지 양을 입력받습니다. -1은 공기청정기입니다.
        int[][] board = new int[rows][cols];
        for (int inputRow = 0; inputRow < board.length; inputRow++) {
            for (int inputCol = 0; inputCol < board[inputRow].length; inputCol++) {
                board[inputRow][inputCol] = scanner.nextInt();
            }
        }

        // 공기청정기는 첫 번째 열의 연속된 두 칸에 있습니다.
        int top = 0;
        while (board[top][0] != -1) {
            top++;
        }
        int bottom = top + 1;

        for (int second = 0; second < seconds; second++) {
            // 2. 확산 결과는 새 배열에 저장합니다.
            // 같은 초에 다른 칸에서 받은 먼지가 다시 확산되면 안 됩니다.
            int[][] next = new int[rows][cols];
            next[top][0] = -1;
            next[bottom][0] = -1;
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    if (board[r][c] > 0) {
                        int amount = board[r][c] / 5;
                        next[r][c] += board[r][c];
                        for (int d = 0; d < 4; d++) {
                            int nr = r + dr[d];
                            int nc = c + dc[d];
                            if (nr >= 0 && nr < rows && nc >= 0 && nc < cols
                                && board[nr][nc] != -1) {
                                next[nr][nc] += amount;
                                next[r][c] -= amount;
                            }
                        }
                    }
                }
            }
            board = next;

            // 3. 위쪽 공기청정기: 반시계 방향으로 먼지를 한 칸씩 옮깁니다.
            for (int r = top - 1; r > 0; r--) {
                board[r][0] = board[r - 1][0];
            }
            for (int c = 0; c + 1 < cols; c++) {
                board[0][c] = board[0][c + 1];
            }
            for (int r = 0; r < top; r++) {
                board[r][cols - 1] = board[r + 1][cols - 1];
            }
            for (int c = cols - 1; c > 1; c--) {
                board[top][c] = board[top][c - 1];
            }
            board[top][1] = 0;
            // 4. 아래쪽 공기청정기: 시계 방향으로 옮깁니다.
            for (int r = bottom + 1; r + 1 < rows; r++) {
                board[r][0] = board[r + 1][0];
            }
            for (int c = 0; c + 1 < cols; c++) {
                board[rows - 1][c] = board[rows - 1][c + 1];
            }
            for (int r = rows - 1; r > bottom; r--) {
                board[r][cols - 1] = board[r - 1][cols - 1];
            }
            for (int c = cols - 1; c > 1; c--) {
                board[bottom][c] = board[bottom][c - 1];
            }
            board[bottom][1] = 0;
        }
        // 5. 공기청정기(-1)를 제외한 미세먼지 양을 더합니다.
        int dust = 0;
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (board[row][col] > 0) {
                    dust += board[row][col];
                }
            }
        }
        System.out.println(dust);
    }

    // 아래, 위, 오른쪽, 왼쪽으로 이동할 때 행과 열의 변화량입니다.
    static int[] dr = {1, -1, 0, 0};
    static int[] dc = {0, 0, 1, -1};
}
