// 원본: python/백준/백트래킹/2239 스도쿠.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        for (int r = 0; r < 9; r++) {
            String line = scanner.next();
            for (int c = 0; c < 9; c++) {
                int value = line.charAt(c) - '0';
                board[r][c] = value;
                if (value == 0) {
                    blanks.add(new int[] {r, c});
                } else {
                    rows[r] |= 1 << value;
                    cols[c] |= 1 << value;
                    boxes[r / 3 * 3 + c / 3] |= 1 << value;
                }
            }
        }
        solve(0);
        for (int[] row : board) {
            for (int value : row) {
                out.append(value);
            }
            out.append('\n');
        }
        System.out.print(out);
    }

    static int[][] board = new int[9][9];
    static int[] rows = new int[9];
    static int[] cols = new int[9];
    static int[] boxes = new int[9];
    static List<int[]> blanks = new ArrayList<>();
    static boolean solve(int index) {
        if (index == blanks.size()) {
            return true;
        }
        int r = blanks.get(index)[0];
        int c = blanks.get(index)[1];
        int box = r / 3 * 3 + c / 3;
        for (int value = 1; value <= 9; value++) {
            int bit = 1 << value;
            if (((rows[r] | cols[c] | boxes[box]) & bit) != 0) {
                continue;
            }
            board[r][c] = value;
            rows[r] |= bit;
            cols[c] |= bit;
            boxes[box] |= bit;
            if (solve(index + 1)) {
                return true;
            }
            rows[r] ^= bit;
            cols[c] ^= bit;
            boxes[box] ^= bit;
            board[r][c] = 0;
        }
        return false;
    }
}
