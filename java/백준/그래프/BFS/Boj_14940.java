// 원본: python/백준/그래프/BFS/14940 쉬운 최단거리.py

package 백준.그래프.BFS;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.StringTokenizer;

public class Boj_14940 {
    static final Input in = new Input();
    static final StringBuilder out = new StringBuilder();
    static final int[] DR = {-1, 0, 1, 0}, DC = {0, 1, 0, -1};

    public static void main(String[] args) throws Exception {
        solve();
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));
        writer.write(out.toString());
        writer.flush();
    }

    static int[] ints(int n) throws IOException {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = in.nextInt();
        }
        return a;
    }

    static int[][] matrix(int n, int m) throws IOException {
        int[][] a = new int[n][];
        for (int i = 0; i < n; i++) {
            a[i] = ints(m);
        }
        return a;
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
        int[][] a = matrix(n, m), d = new int[n][m];
        ArrayDeque<Integer> q = new ArrayDeque<>();
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < m; c++) {
                if (a[r][c] == 2) {
                    q.add(r * m + c);
                } else if (a[r][c] == 1) {
                    d[r][c] = -1;
                }
            }
        }
        while (!q.isEmpty()) {
            int u = q.remove(), r = u / m, c = u % m;
            for (int k = 0; k < 4; k++) {
                int nr = r + DR[k], nc = c + DC[k];
                if (nr >= 0 && nr < n && nc >= 0 && nc < m && d[nr][nc] == -1) {
                    d[nr][nc] = d[r][c] + 1;
                    q.add(nr * m + nc);
                }
            }
        }
        for (int[] row : d) {
            for (int v : row) {
                out.append(v).append(' ');
            }
            out.append('\n');
        }
    }
}
