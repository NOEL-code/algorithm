// 원본: python/백준/구현/14890 경사로.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        slope = scanner.nextInt();
        int[][] board = new int[n][n];
        for (int inputRow = 0; inputRow < board.length; inputRow++) {
            for (int inputCol = 0; inputCol < board[inputRow].length; inputCol++) {
                board[inputRow][inputCol] = scanner.nextInt();
            }
        }
        int answer = 0;
        for (int i = 0; i < n; i++) {
            if (passable(board[i])) {
                answer++;
            }
            int[] col = new int[n];
            for (int r = 0; r < n; r++) {
                col[r] = board[r][i];
            }
            if (passable(col)) {
                answer++;
            }
        }
        out.append(answer);
        System.out.print(out);
    }

    static int slope;
    static boolean passable(int[] line) {
        boolean[] used = new boolean[line.length];
        for (int i = 0; i + 1 < line.length; i++) {
            int diff = line[i + 1] - line[i];
            if (diff == 0) {
                continue;
            }
            if (Math.abs(diff) != 1) {
                return false;
            }
            for (int offset = 0; offset < slope; offset++) {
                int j;
                if (diff == 1) {
                    j = i - offset;
                } else {
                    j = i + 1 + offset;
                }
                int height;
                if (diff == 1) {
                    height = line[i];
                } else {
                    height = line[i + 1];
                }
                if (j < 0 || j >= line.length || used[j] || line[j] != height) {
                    return false;
                }
                used[j] = true;
            }
        }
        return true;
    }
}
