// 원본: python/백준/그래프/BFS/2206 벽 부수고 이동하기.py

package 백준.그래프.BFS;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.StringTokenizer;

public class Boj_2206 {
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
        int[][][] d = new int[n][m][2];
        ArrayDeque<int[]> q = new ArrayDeque<>();
        q.add(new int[] {0, 0, 0});
        d[0][0][0] = 1;
        while (!q.isEmpty()) {
            int[] u = q.remove();
            int r = u[0], c = u[1], b = u[2];
            if (r == n - 1 && c == m - 1) {
                println(d[r][c][b]);
                return;
            }
            for (int k = 0; k < 4; k++) {
                int nr = r + DR[k], nc = c + DC[k];
                if (nr < 0 || nr >= n || nc < 0 || nc >= m) {
                    continue;
                }
                int nb = b + (a[nr][nc] == '1' ? 1 : 0);
                if (nb <= 1 && d[nr][nc][nb] == 0) {
                    d[nr][nc][nb] = d[r][c][b] + 1;
                    q.add(new int[] {nr, nc, nb});
                }
            }
        }
        println(-1);
    }
}
