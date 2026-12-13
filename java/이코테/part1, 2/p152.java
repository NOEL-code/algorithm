// 원본: python/이코테/part1, 2/p152.py

package 이코테.part1_2;

import java.io.*;
import java.util.*;

class IcoTe_p152 {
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
        int n = in.nextInt(), m = in.nextInt();
        int[][] a = readGrid(n, m);
        int[][] d = new int[n][m];
        ArrayDeque<Integer> q = new ArrayDeque<>();
        q.add(0);
        d[0][0] = 1;
        while (!q.isEmpty()) {
            int pos = q.remove(), r = pos / m, c = pos % m;
            for (int k = 0; k < 4; k++) {
                int nr = r + DR[k], nc = c + DC[k];
                if (nr >= 0 && nr < n && nc >= 0 && nc < m && a[nr][nc] == 1 && d[nr][nc] == 0) {
                    d[nr][nc] = d[r][c] + 1;
                    q.add(nr * m + nc);
                }
            }
        }
        println(d[n - 1][m - 1]);
    }

    static int[][] readGrid(int n, int m) throws IOException {
        int[][] a = new int[n][m];
        for (int r = 0; r < n; r++) {
            String s = in.next();
            if (m > 1 && s.length() == m) {
                for (int c = 0; c < m; c++) a[r][c] = s.charAt(c) - '0';
            } else {
                a[r][0] = Integer.parseInt(s);
                for (int c = 1; c < m; c++) a[r][c] = in.nextInt();
            }
        }
        return a;
    }
}
