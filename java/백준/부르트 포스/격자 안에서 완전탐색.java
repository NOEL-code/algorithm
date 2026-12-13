// 원본: python/백준/부르트 포스/격자 안에서 완전탐색.py

package 백준.부르트_포스;

import java.io.*;
import java.util.*;

class DiamondPerimeter {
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

    static int[] ints(int n) throws IOException {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        return a;
    }

    static int[][] matrix(int n, int m) throws IOException {
        int[][] a = new int[n][];
        for (int i = 0; i < n; i++) a[i] = ints(m);
        return a;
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
        int n = in.nextInt();
        int[][] g = matrix(n, n);
        long[][] p = new long[n + 1][n + 1], q = new long[n + 1][n + 1];
        for (int r = 0; r < n; r++)
            for (int c = 0; c < n; c++) {
                p[r + 1][c + 1] = g[r][c] + p[r][c];
                q[r + 1][c] = g[r][c] + q[r][c + 1];
            }
        long best = -1000000000000000000L;
        for (int r = 0; r < n; r++)
            for (int c = 0; c < n; c++)
                for (int a = 1; r + a < n && c + a < n; a++)
                    for (int b = 1; r + a + b < n && c - b >= 0; b++) {
                        int rr = r + a,
                                rc = c + a,
                                br = r + a + b,
                                bc = c + a - b,
                                lr = r + b,
                                lc = c - b;
                        long sum =
                                p[rr + 1][rc + 1]
                                        - p[r][c]
                                        + q[br + 1][bc]
                                        - q[rr][rc + 1]
                                        + p[br + 1][bc + 1]
                                        - p[lr][lc]
                                        + q[lr + 1][lc]
                                        - q[r][c + 1]
                                        - g[r][c]
                                        - g[rr][rc]
                                        - g[br][bc]
                                        - g[lr][lc];
                        best = Math.max(best, sum);
                    }
        println(best);
    }
}
