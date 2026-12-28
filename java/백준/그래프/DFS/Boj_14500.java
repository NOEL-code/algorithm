// 원본: python/백준/그래프/DFS/14500 테트로미노.py

package 백준.그래프.DFS;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Boj_14500 {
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
        n = in.nextInt();
        m = in.nextInt();
        a = matrix(n, m);
        seen = new boolean[n][m];
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < m; c++) {
                seen[r][c] = true;
                tetromino(r, c, 1, a[r][c]);
                seen[r][c] = false;
            }
        }
        println(best);
    }

    static int n, m, best = Integer.MIN_VALUE;
    static int[][] a;
    static boolean[][] seen;

    static void tetromino(int r, int c, int depth, int sum) {
        if (depth == 4) {
            best = Math.max(best, sum);
            return;
        }
        for (int k = 0; k < 4; k++) {
            int nr = r + DR[k], nc = c + DC[k];
            if (nr >= 0 && nr < n && nc >= 0 && nc < m && !seen[nr][nc]) {
                seen[nr][nc] = true;
                if (depth == 2) {
                    tetromino(r, c, depth + 1, sum + a[nr][nc]);
                }
                tetromino(nr, nc, depth + 1, sum + a[nr][nc]);
                seen[nr][nc] = false;
            }
        }
    }
}
