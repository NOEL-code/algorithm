// 원본: python/이코테/part1, 2/part2/1-1v1.py

package 이코테.part1_2.part2;

import java.io.*;
import java.util.*;

class IcoTe_1_1v1 {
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
        int n = in.nextInt(), r = 1, c = 1;
        String cmd;
        while ((cmd = in.next()) != null) {
            int dir = "URDL".indexOf(cmd);
            if (dir < 0) continue;
            int nr = r + DR[dir], nc = c + DC[dir];
            if (nr >= 1 && nr <= n && nc >= 1 && nc <= n) {
                r = nr;
                c = nc;
            }
        }
        println(r + " " + c);
    }
}
