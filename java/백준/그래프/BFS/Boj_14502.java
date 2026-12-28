// 원본: python/백준/그래프/BFS/14502 연구소.py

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

public class Boj_14502 {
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
        int n = in.nextInt(), m = in.nextInt(), ans = 0;
        int[][] a = matrix(n, m);
        List<Integer> empty = new ArrayList<>();
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < m; c++) {
                if (a[r][c] == 0) {
                    empty.add(r * m + c);
                }
            }
        }
        for (int i = 0; i < empty.size(); i++) {
            for (int j = i + 1; j < empty.size(); j++) {
                for (int k = j + 1; k < empty.size(); k++) {
                    int[][] b = new int[n][];
                    ArrayDeque<Integer> q = new ArrayDeque<>();
                    for (int r = 0; r < n; r++) {
                        b[r] = a[r].clone();
                        for (int c = 0; c < m; c++) {
                            if (b[r][c] == 2) {
                                q.add(r * m + c);
                            }
                        }
                    }
                    for (int idx : new int[] {i, j, k}) {
                        int p = empty.get(idx);
                        b[p / m][p % m] = 1;
                    }
                    int safe = empty.size() - 3;
                    while (!q.isEmpty()) {
                        int p = q.remove(), r = p / m, c = p % m;
                        for (int dir = 0; dir < 4; dir++) {
                            int nr = r + DR[dir], nc = c + DC[dir];
                            if (nr >= 0 && nr < n && nc >= 0 && nc < m && b[nr][nc] == 0) {
                                b[nr][nc] = 2;
                                safe--;
                                q.add(nr * m + nc);
                            }
                        }
                    }
                    ans = Math.max(ans, safe);
                }
            }
        }
        println(ans);
    }
}
