// 원본: python/백준/그래프/BFS/2933 미네랄.py

package 백준.그래프.BFS;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Boj_2933 {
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
        int n = in.nextInt(), m = in.nextInt();
        char[][] a = new char[n][];
        for (int i = 0; i < n; i++) {
            a[i] = in.next().toCharArray();
        }
        int k = in.nextInt();
        for (int turn = 0; turn < k; turn++) {
            int row = n - in.nextInt();
            for (int j = 0; j < m; j++) {
                int c = turn % 2 == 0 ? j : m - 1 - j;
                if (a[row][c] == 'x') {
                    a[row][c] = '.';
                    break;
                }
            }
            boolean[][] ground = new boolean[n][m];
            ArrayDeque<Integer> q = new ArrayDeque<>();
            for (int c = 0; c < m; c++) {
                if (a[n - 1][c] == 'x') {
                    ground[n - 1][c] = true;
                    q.add((n - 1) * m + c);
                }
            }
            while (!q.isEmpty()) {
                int u = q.remove(), r = u / m, c = u % m;
                for (int d = 0; d < 4; d++) {
                    int nr = r + DR[d], nc = c + DC[d];
                    if (nr >= 0 && nr < n && nc >= 0 && nc < m && !ground[nr][nc]
                        && a[nr][nc] == 'x') {
                        ground[nr][nc] = true;
                        q.add(nr * m + nc);
                    }
                }
            }
            List<int[]> floating = new ArrayList<>();
            for (int r = 0; r < n; r++) {
                for (int c = 0; c < m; c++) {
                    if (a[r][c] == 'x' && !ground[r][c]) {
                        floating.add(new int[] {r, c});
                        a[r][c] = '.';
                    }
                }
            }
            if (!floating.isEmpty()) {
                int drop = n;
                for (int[] p : floating) {
                    int r = p[0] + 1;
                    while (r < n && a[r][p[1]] == '.') {
                        r++;
                    }
                    drop = Math.min(drop, r - p[0] - 1);
                }
                for (int[] p : floating) {
                    a[p[0] + drop][p[1]] = 'x';
                }
            }
        }
        for (char[] row : a) {
            println(new String(row));
        }
    }
}
