// 원본: python/백준/그래프/BFS/17836 공주님을 구해라.py

package 백준.그래프.BFS;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Boj_17836 {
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
        int n = in.nextInt(), m = in.nextInt(), limit = in.nextInt();
        int[][] a = matrix(n, m);
        int[][][] d = new int[n][m][2];
        for (int[][] row : d) {
            for (int[] cell : row) {
                Arrays.fill(cell, -1);
            }
        }
        ArrayDeque<int[]> q = new ArrayDeque<>();
        int sword = a[0][0] == 2 ? 1 : 0;
        q.add(new int[] {0, 0, sword});
        d[0][0][sword] = 0;
        while (!q.isEmpty()) {
            int[] u = q.remove();
            int r = u[0], c = u[1], s = u[2];
            if (r == n - 1 && c == m - 1) {
                println(d[r][c][s] <= limit ? d[r][c][s] : "Fail");
                return;
            }
            for (int k = 0; k < 4; k++) {
                int nr = r + DR[k], nc = c + DC[k];
                if (nr < 0 || nr >= n || nc < 0 || nc >= m || s == 0 && a[nr][nc] == 1) {
                    continue;
                }
                int ns = s == 1 || a[nr][nc] == 2 ? 1 : 0;
                if (d[nr][nc][ns] < 0) {
                    d[nr][nc][ns] = d[r][c][s] + 1;
                    q.add(new int[] {nr, nc, ns});
                }
            }
        }
        println("Fail");
    }
}
