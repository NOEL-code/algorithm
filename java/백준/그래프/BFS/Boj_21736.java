// 원본: python/백준/그래프/BFS/21736 헌내기는 친구가 필요해.py

package 백준.그래프.BFS;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.StringTokenizer;

public class Boj_21736 {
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
        int n = in.nextInt(), m = in.nextInt(), ans = 0;
        char[][] a = new char[n][];
        ArrayDeque<Integer> q = new ArrayDeque<>();
        for (int r = 0; r < n; r++) {
            a[r] = in.next().toCharArray();
            for (int c = 0; c < m; c++) {
                if (a[r][c] == 'I') {
                    q.add(r * m + c);
                    a[r][c] = 'X';
                }
            }
        }
        while (!q.isEmpty()) {
            int u = q.remove(), r = u / m, c = u % m;
            for (int k = 0; k < 4; k++) {
                int nr = r + DR[k], nc = c + DC[k];
                if (nr >= 0 && nr < n && nc >= 0 && nc < m && a[nr][nc] != 'X') {
                    if (a[nr][nc] == 'P') {
                        ans++;
                    }
                    a[nr][nc] = 'X';
                    q.add(nr * m + nc);
                }
            }
        }
        println(ans == 0 ? "TT" : ans);
    }
}
