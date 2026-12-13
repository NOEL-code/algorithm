// 원본: python/이코테/part1, 2/p149.py

package 이코테.part1_2;

import java.io.*;
import java.util.*;

class IcoTe_p149 {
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
        int ans = 0;
        for (int r = 0; r < n; r++)
            for (int c = 0; c < m; c++)
                if (a[r][c] == 0) {
                    ans++;
                    ArrayDeque<Integer> q = new ArrayDeque<>();
                    q.add(r * m + c);
                    a[r][c] = 1;
                    while (!q.isEmpty()) {
                        int u = q.remove(), x = u / m, y = u % m;
                        for (int k = 0; k < 4; k++) {
                            int nx = x + DR[k], ny = y + DC[k];
                            if (nx >= 0 && nx < n && ny >= 0 && ny < m && a[nx][ny] == 0) {
                                a[nx][ny] = 1;
                                q.add(nx * m + ny);
                            }
                        }
                    }
                }
        println(ans);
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
