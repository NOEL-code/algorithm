// 원본: python/백준/그래프/BFS/1012 유기농 배추.py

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

public class Boj_1012 {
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
        int t = in.nextInt();
        while (t-- > 0) {
            int m = in.nextInt(), n = in.nextInt(), k = in.nextInt();
            char[][] a = new char[n][m];
            while (k-- > 0) {
                int c = in.nextInt(), r = in.nextInt();
                a[r][c] = '1';
            }
            println(components(a, '1', false).size());
        }
    }

    static List<Integer> components(char[][] a, char target, boolean weak) {
        int n = a.length, m = a[0].length;
        boolean[][] seen = new boolean[n][m];
        List<Integer> sizes = new ArrayList<>();
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < m; c++) {
                if (!seen[r][c] && (target == '*' || a[r][c] == target)) {
                    int count = 0;
                    char color = a[r][c];
                    ArrayDeque<Integer> q = new ArrayDeque<>();
                    q.add(r * m + c);
                    seen[r][c] = true;
                    while (!q.isEmpty()) {
                        int u = q.remove(), x = u / m, y = u % m;
                        count++;
                        for (int k = 0; k < 4; k++) {
                            int nr = x + DR[k], nc = y + DC[k];
                            if (nr < 0 || nr >= n || nc < 0 || nc >= m || seen[nr][nc]) {
                                continue;
                            }
                            char next = a[nr][nc];
                            if (next == color || (weak && next != 'B' && color != 'B')) {
                                seen[nr][nc] = true;
                                q.add(nr * m + nc);
                            }
                        }
                    }
                    sizes.add(count);
                }
            }
        }
        return sizes;
    }
}
