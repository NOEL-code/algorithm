// 원본: python/이코테/part1, 2/part2/1-3v1.py

package 이코테.part1_2.part2;

import java.io.*;
import java.util.*;

class IcoTe_1_3v1 {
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
        String pos = in.next();
        int r = pos.charAt(1) - '1', c = pos.charAt(0) - 'a', ans = 0;
        int[] dr = {-2, -2, -1, -1, 1, 1, 2, 2}, dc = {-1, 1, -2, 2, -2, 2, -1, 1};
        for (int i = 0; i < 8; i++)
            if (r + dr[i] >= 0 && r + dr[i] < 8 && c + dc[i] >= 0 && c + dc[i] < 8) ans++;
        println(ans);
    }
}
