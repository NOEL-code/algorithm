// 원본: python/백준/구현/14503 로봇 청소기.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        int r = scanner.nextInt();
        int c = scanner.nextInt();
        int direction = scanner.nextInt();
        int[][] room = new int[n][m];
        for (int inputRow = 0; inputRow < room.length; inputRow++) {
            for (int inputCol = 0; inputCol < room[inputRow].length; inputCol++) {
                room[inputRow][inputCol] = scanner.nextInt();
            }
        }
        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};
        int cleaned = 0;
        while (true) {
            if (room[r][c] == 0) {
                room[r][c] = 2;
                cleaned++;
            }
            boolean moved = false;
            for (int i = 0; i < 4; i++) {
                direction = (direction + 3) % 4;
                int nr = r + dr[direction];
                int nc = c + dc[direction];
                if (nr >= 0 && nr < n && nc >= 0 && nc < m && room[nr][nc] == 0) {
                    r = nr;
                    c = nc;
                    moved = true;
                    break;
                }
            }
            if (moved) {
                continue;
            }
            int nr = r - dr[direction];
            int nc = c - dc[direction];
            if (nr < 0 || nr >= n || nc < 0 || nc >= m || room[nr][nc] == 1) {
                break;
            }
            r = nr;
            c = nc;
        }
        out.append(cleaned);
        System.out.print(out);
    }
}
