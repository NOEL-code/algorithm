// 원본: python/백준/그래프/다이젝스트라/1261 알고스팟.py

package 백준.그래프.다이젝스트라;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Boj_1261 {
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
                if (line == null) {
                    return null;
                }
                tokens = new StringTokenizer(line);
            }
            return tokens.nextToken();
        }

        int nextInt() throws IOException {
            return Integer.parseInt(next());
        }
    }

    static void solve() throws Exception {
        int m = in.nextInt(), n = in.nextInt();
        char[][] a = new char[n][];
        for (int i = 0; i < n; i++) {
            a[i] = in.next().toCharArray();
        }
        int[][] d = new int[n][m];
        for (int[] row : d) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        ArrayDeque<Integer> q = new ArrayDeque<>();
        d[0][0] = 0;
        q.add(0);
        while (!q.isEmpty()) {
            int u = q.removeFirst(), r = u / m, c = u % m;
            for (int k = 0; k < 4; k++) {
                int nr = r + DR[k], nc = c + DC[k];
                if (nr < 0 || nr >= n || nc < 0 || nc >= m) {
                    continue;
                }
                int w = a[nr][nc] - '0';
                if (d[nr][nc] > d[r][c] + w) {
                    d[nr][nc] = d[r][c] + w;
                    if (w == 0) {
                        q.addFirst(nr * m + nc);
                    } else {
                        q.addLast(nr * m + nc);
                    }
                }
            }
        }
        println(d[n - 1][m - 1]);
    }
}
