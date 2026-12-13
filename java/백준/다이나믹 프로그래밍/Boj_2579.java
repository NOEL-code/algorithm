// 원본: python/백준/다이나믹 프로그래밍/2579 계단 오르기.py

package 백준.다이나믹_프로그래밍;

import java.io.*;
import java.util.*;

public class Boj_2579 {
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
        int n = in.nextInt();
        int[] a = new int[n + 1], d = new int[n + 1];
        for (int i = 1; i <= n; i++) a[i] = in.nextInt();
        for (int i = 1; i <= n; i++)
            d[i] =
                    a[i]
                            + Math.max(
                                    i >= 2 ? d[i - 2] : 0,
                                    i >= 2 ? a[i - 1] + (i >= 3 ? d[i - 3] : 0) : 0);
        println(d[n]);
    }
}
