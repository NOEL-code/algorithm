// 원본: python/이코테/part1, 2/p259.py

package 이코테.part1_2;

import java.io.*;
import java.util.*;

class IcoTe_p259 {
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
        int n = in.nextInt(), m = in.nextInt();
        int[][] d = new int[n + 1][n + 1];
        for (int i = 1; i <= n; i++) {
            Arrays.fill(d[i], 1000000);
            d[i][i] = 0;
        }
        while (m-- > 0) {
            int a = in.nextInt(), b = in.nextInt();
            d[a][b] = d[b][a] = 1;
        }
        int x = in.nextInt(), via = in.nextInt();
        for (int k = 1; k <= n; k++)
            for (int i = 1; i <= n; i++)
                for (int j = 1; j <= n; j++) d[i][j] = Math.min(d[i][j], d[i][k] + d[k][j]);
        int ans = d[1][via] + d[via][x];
        println(ans >= 1000000 ? -1 : ans);
    }
}
