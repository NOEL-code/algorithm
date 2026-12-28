// 원본: python/백준/그래프/BFS/16236 아기 상어.py

package 백준.그래프.BFS;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Boj_16236 {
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
        int n = in.nextInt(), r = 0, c = 0, size = 2, eaten = 0, time = 0;
        int[][] a = matrix(n, n);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (a[i][j] == 9) {
                    r = i;
                    c = j;
                    a[i][j] = 0;
                }
            }
        }
        while (true) {
            int[][] d = new int[n][n];
            for (int[] row : d) {
                Arrays.fill(row, -1);
            }
            ArrayDeque<Integer> q = new ArrayDeque<>();
            q.add(r * n + c);
            d[r][c] = 0;
            int bestR = -1, bestC = -1, bestD = Integer.MAX_VALUE;
            while (!q.isEmpty()) {
                int u = q.remove(), x = u / n, y = u % n;
                if (d[x][y] > bestD) {
                    continue;
                }
                if (a[x][y] > 0 && a[x][y] < size) {
                    if (d[x][y] < bestD || x < bestR || x == bestR && y < bestC) {
                        bestD = d[x][y];
                        bestR = x;
                        bestC = y;
                    }
                    continue;
                }
                for (int k = 0; k < 4; k++) {
                    int nx = x + DR[k], ny = y + DC[k];
                    if (nx >= 0 && nx < n && ny >= 0 && ny < n && a[nx][ny] <= size
                        && d[nx][ny] < 0) {
                        d[nx][ny] = d[x][y] + 1;
                        q.add(nx * n + ny);
                    }
                }
            }
            if (bestR < 0) {
                break;
            }
            r = bestR;
            c = bestC;
            a[r][c] = 0;
            time += bestD;
            if (++eaten == size) {
                size++;
                eaten = 0;
            }
        }
        println(time);
    }
}
