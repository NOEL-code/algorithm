// 원본: python/백준/그래프/BFS/2589 보물섬.py

package 백준.그래프.BFS;

import java.io.*;
import java.util.*;

public class Boj_2589 {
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
        int n = in.nextInt(), m = in.nextInt(), ans = 0;
        char[][] a = new char[n][];
        for (int i = 0; i < n; i++) a[i] = in.next().toCharArray();
        for (int r = 0; r < n; r++)
            for (int c = 0; c < m; c++)
                if (a[r][c] == 'L') {
                    int[][] d = new int[n][m];
                    for (int[] row : d) Arrays.fill(row, -1);
                    ArrayDeque<Integer> q = new ArrayDeque<>();
                    q.add(r * m + c);
                    d[r][c] = 0;
                    while (!q.isEmpty()) {
                        int u = q.remove(), x = u / m, y = u % m;
                        ans = Math.max(ans, d[x][y]);
                        for (int k = 0; k < 4; k++) {
                            int nx = x + DR[k], ny = y + DC[k];
                            if (nx >= 0
                                    && nx < n
                                    && ny >= 0
                                    && ny < m
                                    && a[nx][ny] == 'L'
                                    && d[nx][ny] < 0) {
                                d[nx][ny] = d[x][y] + 1;
                                q.add(nx * m + ny);
                            }
                        }
                    }
                }
        println(ans);
    }
}
