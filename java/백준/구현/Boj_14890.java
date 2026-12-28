// 원본: python/백준/구현/14890 경사로.py

package 백준.구현;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Boj_14890 {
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
        int n = in.nextInt(), l = in.nextInt(), ans = 0;
        int[][] a = matrix(n, n);
        for (int i = 0; i < n; i++) {
            if (slope(a[i], l)) {
                ans++;
            }
            int[] col = new int[n];
            for (int j = 0; j < n; j++) {
                col[j] = a[j][i];
            }
            if (slope(col, l)) {
                ans++;
            }
        }
        println(ans);
    }

    static boolean slope(int[] a, int len) {
        boolean[] used = new boolean[a.length];
        for (int i = 0; i < a.length - 1; i++) {
            int diff = a[i + 1] - a[i];
            if (diff == 0) {
                continue;
            }
            if (Math.abs(diff) > 1) {
                return false;
            }
            for (int j = 0; j < len; j++) {
                int idx = diff == 1 ? i - j : i + 1 + j, height = diff == 1 ? a[i] : a[i + 1];
                if (idx < 0 || idx >= a.length || used[idx] || a[idx] != height) {
                    return false;
                }
                used[idx] = true;
            }
        }
        return true;
    }
}
