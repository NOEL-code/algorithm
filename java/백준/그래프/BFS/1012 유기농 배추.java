// 원본: python/백준/그래프/BFS/1012 유기농 배추.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

public class Main {
    // 아래, 위, 오른쪽, 왼쪽으로 이동할 때 행과 열의 변화량입니다.
    static int[] rowChange = {1, -1, 0, 0};
    static int[] colChange = {0, 0, 1, -1};

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int testCount = scanner.nextInt();
        StringBuilder output = new StringBuilder();

        for (int test = 0; test < testCount; test++) {
            int cols = scanner.nextInt();
            int rows = scanner.nextInt();
            int cabbageCount = scanner.nextInt();
            int[][] board = new int[rows][cols];

            for (int i = 0; i < cabbageCount; i++) {
                // 입력은 x(열), y(행) 순서이고 배열은 [행][열] 순서입니다.
                int col = scanner.nextInt();
                int row = scanner.nextInt();
                board[row][col] = 1;
            }

            int wormCount = 0;
            for (int row = 0; row < rows; row++) {
                for (int col = 0; col < cols; col++) {
                    if (board[row][col] == 1) {
                        // 연결된 배추를 모두 방문하면 지렁이 한 마리로 처리됩니다.
                        bfs(board, row, col);
                        wormCount++;
                    }
                }
            }
            output.append(wormCount).append('\n');
        }
        System.out.print(output);
    }

    static void bfs(int[][] board, int startRow, int startCol) {
        int rows = board.length;
        int cols = board[0].length;
        Queue<int[]> queue = new ArrayDeque<>();

        // Python의 (row, col) 대신 길이가 2인 int 배열로 좌표를 저장합니다.
        int[] startPosition = {startRow, startCol};
        queue.offer(startPosition);
        board[startRow][startCol] = 0;

        while (!queue.isEmpty()) {
            int[] position = queue.poll();
            int row = position[0];
            int col = position[1];

            for (int direction = 0; direction < 4; direction++) {
                int nextRow = row + rowChange[direction];
                int nextCol = col + colChange[direction];

                if (nextRow < 0 || nextRow >= rows || nextCol < 0 || nextCol >= cols) {
                    continue;
                }
                if (board[nextRow][nextCol] != 1) {
                    continue;
                }

                // 큐에 넣을 때 0으로 바꿔서 같은 배추를 여러 번 넣지 않습니다.
                board[nextRow][nextCol] = 0;
                int[] nextPosition = {nextRow, nextCol};
                queue.offer(nextPosition);
            }
        }
    }
}
