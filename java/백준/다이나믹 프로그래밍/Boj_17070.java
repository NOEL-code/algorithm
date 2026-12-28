// 원본: python/백준/다이나믹 프로그래밍/17070 파이프 옮기기 1.py

package 백준.다이나믹_프로그래밍;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Boj_17070 {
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
        int n = in.nextInt();
        int[][] a = matrix(n, n);
        long[][][] d = new long[n][n][3];
        d[0][1][0] = 1;
        for (int r = 0; r < n; r++) {
            for (int c = 1; c < n; c++) {
                if (a[r][c] != 0) {
                    continue;
                }
                if (c + 1 < n && a[r][c + 1] == 0) {
                    d[r][c + 1][0] += d[r][c][0] + d[r][c][2];
                }
                if (r + 1 < n && a[r + 1][c] == 0) {
                    d[r + 1][c][1] += d[r][c][1] + d[r][c][2];
                }
                if (r + 1 < n && c + 1 < n && a[r + 1][c] == 0 && a[r][c + 1] == 0
                    && a[r + 1][c + 1] == 0) {
                    d[r + 1][c + 1][2] += d[r][c][0] + d[r][c][1] + d[r][c][2];
                }
            }
        }
        println(Arrays.stream(d[n - 1][n - 1]).sum());
    }
}
