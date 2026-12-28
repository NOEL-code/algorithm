// 원본: python/백준/그래프/BFS/16234 인구 이동.py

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

public class Boj_16234 {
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
        int n = in.nextInt(), low = in.nextInt(), high = in.nextInt(), days = 0;
        int[][] a = matrix(n, n);
        while (true) {
            boolean[][] seen = new boolean[n][n];
            int[][] next = new int[n][];
            for (int i = 0; i < n; i++) {
                next[i] = a[i].clone();
            }
            boolean changed = false;
            for (int r = 0; r < n; r++) {
                for (int c = 0; c < n; c++) {
                    if (!seen[r][c]) {
                        List<Integer> group = new ArrayList<>();
                        ArrayDeque<Integer> q = new ArrayDeque<>();
                        q.add(r * n + c);
                        seen[r][c] = true;
                        int sum = 0;
                        while (!q.isEmpty()) {
                            int u = q.remove(), x = u / n, y = u % n;
                            group.add(u);
                            sum += a[x][y];
                            for (int k = 0; k < 4; k++) {
                                int nx = x + DR[k], ny = y + DC[k];
                                if (nx < 0 || nx >= n || ny < 0 || ny >= n || seen[nx][ny]) {
                                    continue;
                                }
                                int diff = Math.abs(a[x][y] - a[nx][ny]);
                                if (diff >= low && diff <= high) {
                                    seen[nx][ny] = true;
                                    q.add(nx * n + ny);
                                }
                            }
                        }
                        for (int p : group) {
                            int value = sum / group.size();
                            if (a[p / n][p % n] != value) {
                                changed = true;
                            }
                            next[p / n][p % n] = value;
                        }
                    }
                }
            }
            if (!changed) {
                break;
            }
            a = next;
            days++;
        }
        println(days);
    }
}
