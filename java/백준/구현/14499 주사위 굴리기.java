// 원본: python/백준/구현/14499 주사위 굴리기.py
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
        int commands = scanner.nextInt();
        int[][] board = new int[n][m];
        for (int inputRow = 0; inputRow < board.length; inputRow++) {
            for (int inputCol = 0; inputCol < board[inputRow].length; inputCol++) {
                board[inputRow][inputCol] = scanner.nextInt();
            }
        }
        int[] dice = new int[6];
        int[] dr = {0, 0, 0, -1, 1};
        int[] dc = {0, 1, -1, 0, 0};
        for (int repeat1 = 0; repeat1 < commands; repeat1++) {
            int direction = scanner.nextInt();
            int nr = r + dr[direction];
            int nc = c + dc[direction];
            if (nr < 0 || nr >= n || nc < 0 || nc >= m) {
                continue;
            }
            r = nr;
            c = nc;
            int top = dice[0];
            int bottom = dice[1];
            int north = dice[2];
            int south = dice[3];
            int west = dice[4];
            int east = dice[5];
            switch (direction) {
                case 1:
                    dice = new int[] {west, east, north, south, bottom, top};
                    break;
                case 2:
                    dice = new int[] {east, west, north, south, top, bottom};
                    break;
                case 3:
                    dice = new int[] {south, north, top, bottom, west, east};
                    break;
                case 4:
                    dice = new int[] {north, south, bottom, top, west, east};
                    break;
            }
            if (board[r][c] == 0) {
                board[r][c] = dice[1];
            } else {
                dice[1] = board[r][c];
                board[r][c] = 0;
            }
            out.append(dice[0]).append('\n');
        }
        System.out.print(out);
    }
}
