// 원본: python/백준/그래프/BFS/2573 빙산.py

package 백준.그래프.BFS;

import java.io.*;
import java.util.*;

public class Boj_2573 {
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

    static int[] ints(int n) throws IOException {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        return a;
    }

    static int[][] matrix(int n, int m) throws IOException {
        int[][] a = new int[n][];
        for (int i = 0; i < n; i++) a[i] = ints(m);
        return a;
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
        int n = in.nextInt(), m = in.nextInt(), years = 0;
        int[][] a = matrix(n, m);
        while (true) {
            int groups = 0;
            boolean[][] seen = new boolean[n][m];
            for (int r = 0; r < n; r++)
                for (int c = 0; c < m; c++)
                    if (a[r][c] > 0 && !seen[r][c]) {
                        groups++;
                        ArrayDeque<Integer> q = new ArrayDeque<>();
                        q.add(r * m + c);
                        seen[r][c] = true;
                        while (!q.isEmpty()) {
                            int u = q.remove(), x = u / m, y = u % m;
                            for (int k = 0; k < 4; k++) {
                                int nx = x + DR[k], ny = y + DC[k];
                                if (nx >= 0
                                        && nx < n
                                        && ny >= 0
                                        && ny < m
                                        && a[nx][ny] > 0
                                        && !seen[nx][ny]) {
                                    seen[nx][ny] = true;
                                    q.add(nx * m + ny);
                                }
                            }
                        }
                    }
            if (groups != 1) {
                println(groups >= 2 ? years : 0);
                return;
            }
            int[][] next = new int[n][m];
            for (int r = 0; r < n; r++)
                for (int c = 0; c < m; c++) {
                    int water = 0;
                    for (int k = 0; k < 4; k++) {
                        int nr = r + DR[k], nc = c + DC[k];
                        if (nr >= 0 && nr < n && nc >= 0 && nc < m && a[nr][nc] == 0) water++;
                    }
                    next[r][c] = Math.max(0, a[r][c] - water);
                }
            a = next;
            years++;
        }
    }
}
