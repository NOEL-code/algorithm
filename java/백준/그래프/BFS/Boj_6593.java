// 원본: python/백준/그래프/BFS/6593 상범 빌딩.py

package 백준.그래프.BFS;

import java.io.*;
import java.util.*;

public class Boj_6593 {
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
        while (true) {
            int l = in.nextInt(), r = in.nextInt(), c = in.nextInt();
            if (l == 0 && r == 0 && c == 0) break;
            char[][][] a = new char[l][r][];
            int[][][] d = new int[l][r][c];
            ArrayDeque<int[]> q = new ArrayDeque<>();
            for (int z = 0; z < l; z++)
                for (int x = 0; x < r; x++) {
                    a[z][x] = in.next().toCharArray();
                    Arrays.fill(d[z][x], -1);
                    for (int y = 0; y < c; y++)
                        if (a[z][x][y] == 'S') {
                            q.add(new int[] {z, x, y});
                            d[z][x][y] = 0;
                        }
                }
            int ans = -1;
            int[] dz = {1, -1, 0, 0, 0, 0}, dx = {0, 0, 1, -1, 0, 0}, dy = {0, 0, 0, 0, 1, -1};
            while (!q.isEmpty()) {
                int[] u = q.remove();
                int z = u[0], x = u[1], y = u[2];
                if (a[z][x][y] == 'E') {
                    ans = d[z][x][y];
                    break;
                }
                for (int k = 0; k < 6; k++) {
                    int nz = z + dz[k], nx = x + dx[k], ny = y + dy[k];
                    if (nz >= 0
                            && nz < l
                            && nx >= 0
                            && nx < r
                            && ny >= 0
                            && ny < c
                            && a[nz][nx][ny] != '#'
                            && d[nz][nx][ny] < 0) {
                        d[nz][nx][ny] = d[z][x][y] + 1;
                        q.add(new int[] {nz, nx, ny});
                    }
                }
            }
            println(ans < 0 ? "Trapped!" : "Escaped in " + ans + " minute(s).");
        }
    }
}
