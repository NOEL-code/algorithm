// 원본: python/백준/그래프/BFS/5427 불.py

package 백준.그래프.BFS;

import java.io.*;
import java.util.*;

public class Boj_5427 {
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
        int t = in.nextInt();
        while (t-- > 0) {
            int m = in.nextInt(), n = in.nextInt(), start = 0;
            char[][] a = new char[n][];
            int[][] fire = new int[n][m], d = new int[n][m];
            ArrayDeque<Integer> q = new ArrayDeque<>();
            for (int r = 0; r < n; r++) {
                a[r] = in.next().toCharArray();
                Arrays.fill(fire[r], Integer.MAX_VALUE);
                Arrays.fill(d[r], -1);
                for (int c = 0; c < m; c++) {
                    if (a[r][c] == '*') {
                        fire[r][c] = 0;
                        q.add(r * m + c);
                    }
                    if (a[r][c] == '@') start = r * m + c;
                }
            }
            while (!q.isEmpty()) {
                int u = q.remove(), r = u / m, c = u % m;
                for (int k = 0; k < 4; k++) {
                    int nr = r + DR[k], nc = c + DC[k];
                    if (nr >= 0
                            && nr < n
                            && nc >= 0
                            && nc < m
                            && a[nr][nc] != '#'
                            && fire[nr][nc] == Integer.MAX_VALUE) {
                        fire[nr][nc] = fire[r][c] + 1;
                        q.add(nr * m + nc);
                    }
                }
            }
            q.add(start);
            d[start / m][start % m] = 0;
            int ans = -1;
            while (!q.isEmpty() && ans < 0) {
                int u = q.remove(), r = u / m, c = u % m;
                for (int k = 0; k < 4; k++) {
                    int nr = r + DR[k], nc = c + DC[k], time = d[r][c] + 1;
                    if (nr < 0 || nr >= n || nc < 0 || nc >= m) {
                        ans = time;
                        break;
                    }
                    if (a[nr][nc] != '#' && d[nr][nc] < 0 && fire[nr][nc] > time) {
                        d[nr][nc] = time;
                        q.add(nr * m + nc);
                    }
                }
            }
            println(ans < 0 ? "IMPOSSIBLE" : ans);
        }
    }
}
