// 원본: python/백준/백트래킹/15683 감시.py

package 백준.백트래킹;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Boj_15683 {
    static final Input in = new Input();
    static final StringBuilder out = new StringBuilder();
    static final int[] DR = {-1, 0, 1, 0}, DC = {0, 1, 0, -1};

    public static void main(String[] args) throws Exception {
        solve();
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));
        writer.write(out.toString());
        writer.flush();
    }

    static void println(Object value) {
        out.append(value).append('\n');
    }

    static int[] ints(int n) throws IOException {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = in.nextInt();
        }
        return a;
    }

    static int[][] matrix(int n, int m) throws IOException {
        int[][] a = new int[n][];
        for (int i = 0; i < n; i++) {
            a[i] = ints(m);
        }
        return a;
    }

    static class Input {
        final BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer tokens;

        String next() throws IOException {
            while (tokens == null || !tokens.hasMoreTokens()) {
                String line = reader.readLine();
                if (line == null) {
                    return null;
                }
                tokens = new StringTokenizer(line);
            }
            return tokens.nextToken();
        }

        int nextInt() throws IOException {
            return Integer.parseInt(next());
        }
    }

    static void solve() throws Exception {
        rows = in.nextInt();
        cols = in.nextInt();
        board = matrix(rows, cols);
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (board[r][c] >= 1 && board[r][c] <= 5) {
                    cameras.add(new int[] {r, c, board[r][c]});
                }
            }
        }
        watch(0);
        println(best);
    }

    static int rows, cols, best = Integer.MAX_VALUE;
    static int[][] board;
    static List<int[]> cameras = new ArrayList<>();
    static final int[][][] OPTIONS = {{}, {{0}, {1}, {2}, {3}}, {{0, 2}, {1, 3}},
        {{0, 1}, {1, 2}, {2, 3}, {3, 0}}, {{0, 1, 2}, {1, 2, 3}, {2, 3, 0}, {3, 0, 1}},
        {{0, 1, 2, 3}}};

    static void watch(int i) {
        if (i == cameras.size()) {
            int count = 0;
            for (int[] row : board) {
                for (int v : row) {
                    if (v == 0) {
                        count++;
                    }
                }
            }
            best = Math.min(best, count);
            return;
        }
        int[] cam = cameras.get(i);
        for (int[] dirs : OPTIONS[cam[2]]) {
            List<int[]> changed = new ArrayList<>();
            for (int dir : dirs) {
                int r = cam[0] + DR[dir], c = cam[1] + DC[dir];
                while (r >= 0 && r < rows && c >= 0 && c < cols && board[r][c] != 6) {
                    if (board[r][c] == 0) {
                        board[r][c] = -1;
                        changed.add(new int[] {r, c});
                    }
                    r += DR[dir];
                    c += DC[dir];
                }
            }
            watch(i + 1);
            for (int[] p : changed) {
                board[p[0]][p[1]] = 0;
            }
        }
    }
}
