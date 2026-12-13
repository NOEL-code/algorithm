// 원본: python/백준/백트래킹/2239 스도쿠.py

package 백준.백트래킹;

import java.io.*;
import java.util.*;

public class Boj_2239 {
    static final Input in = new Input();
    static final StringBuilder out = new StringBuilder();

    public static void main(String[] args) throws Exception {
        solve();
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));
        writer.write(out.toString());
        writer.flush();
    }

    static void println(Object value) {
        out.append(value).append('\n');
    }

    static class Input {
        final BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer tokens;

        String next() throws IOException {
            while (tokens == null || !tokens.hasMoreTokens()) {
                String line = reader.readLine();
                if (line == null) return null;
                tokens = new StringTokenizer(line);
            }
            return tokens.nextToken();
        }

        int nextInt() throws IOException {
            return Integer.parseInt(next());
        }

        long nextLong() throws IOException {
            return Long.parseLong(next());
        }

        String line() throws IOException {
            tokens = null;
            return reader.readLine();
        }
    }

    static void solve() throws Exception {
        board = new int[9][9];
        for (int r = 0; r < 9; r++) {
            String s = in.next();
            for (int c = 0; c < 9; c++) board[r][c] = s.charAt(c) - '0';
        }
        sudoku(0);
        for (int[] row : board) {
            for (int x : row) out.append(x);
            out.append('\n');
        }
    }

    static int[][] board;

    static boolean sudoku(int pos) {
        if (pos == 81) return true;
        int r = pos / 9, c = pos % 9;
        if (board[r][c] != 0) return sudoku(pos + 1);
        for (int v = 1; v <= 9; v++) {
            boolean ok = true;
            for (int i = 0; i < 9; i++)
                if (board[r][i] == v
                        || board[i][c] == v
                        || board[r / 3 * 3 + i / 3][c / 3 * 3 + i % 3] == v) ok = false;
            if (ok) {
                board[r][c] = v;
                if (sudoku(pos + 1)) return true;
                board[r][c] = 0;
            }
        }
        return false;
    }
}
