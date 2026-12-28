// 원본: python/백준/구현/17144 미세먼지 안녕.py

package 백준.구현;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Boj_17144 {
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
        int n = in.nextInt(), m = in.nextInt(), t = in.nextInt(), top = -1;
        int[][] a = matrix(n, m);
        for (int r = 0; r < n; r++) {
            if (a[r][0] == -1) {
                top = r;
                break;
            }
        }
        while (t-- > 0) {
            int[][] b = new int[n][m];
            b[top][0] = b[top + 1][0] = -1;
            for (int r = 0; r < n; r++) {
                for (int c = 0; c < m; c++) {
                    if (a[r][c] > 0) {
                        int spread = a[r][c] / 5, count = 0;
                        for (int k = 0; k < 4; k++) {
                            int nr = r + DR[k], nc = c + DC[k];
                            if (nr >= 0 && nr < n && nc >= 0 && nc < m && a[nr][nc] != -1) {
                                b[nr][nc] += spread;
                                count++;
                            }
                        }
                        b[r][c] += a[r][c] - spread * count;
                    }
                }
            }
            a = b;
            for (int r = top - 1; r > 0; r--) {
                a[r][0] = a[r - 1][0];
            }
            for (int c = 0; c < m - 1; c++) {
                a[0][c] = a[0][c + 1];
            }
            for (int r = 0; r < top; r++) {
                a[r][m - 1] = a[r + 1][m - 1];
            }
            for (int c = m - 1; c > 1; c--) {
                a[top][c] = a[top][c - 1];
            }
            a[top][1] = 0;
            int bot = top + 1;
            for (int r = bot + 1; r < n - 1; r++) {
                a[r][0] = a[r + 1][0];
            }
            for (int c = 0; c < m - 1; c++) {
                a[n - 1][c] = a[n - 1][c + 1];
            }
            for (int r = n - 1; r > bot; r--) {
                a[r][m - 1] = a[r - 1][m - 1];
            }
            for (int c = m - 1; c > 1; c--) {
                a[bot][c] = a[bot][c - 1];
            }
            a[bot][1] = 0;
        }
        long ans = 0;
        for (int[] row : a) {
            for (int v : row) {
                if (v > 0) {
                    ans += v;
                }
            }
        }
        println(ans);
    }
}
