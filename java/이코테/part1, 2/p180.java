// 원본: python/이코테/part1, 2/p180.py

package 이코테.part1_2;

import java.io.*;
import java.util.*;

class IcoTe_p180 {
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
        String[][] a = new String[n][2];
        for (int i = 0; i < n; i++) {
            a[i][0] = in.next();
            a[i][1] = in.next();
        }
        Arrays.sort(a, Comparator.comparingInt(x -> Integer.parseInt(x[1])));
        for (String[] s : a) out.append(s[0]).append(' ');
    }
}
