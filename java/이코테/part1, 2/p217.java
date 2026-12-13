// 원본: python/이코테/part1, 2/p217.py

package 이코테.part1_2;

import java.io.*;
import java.util.*;

class IcoTe_p217 {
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
        int[] d = new int[n + 1];
        for (int i = 2; i <= n; i++) {
            d[i] = d[i - 1] + 1;
            for (int k : new int[] {2, 3, 5}) if (i % k == 0) d[i] = Math.min(d[i], d[i / k] + 1);
        }
        println(d[n]);
    }
}
