// 원본: python/이코테/part1, 2/part2/게임개발.py

package 이코테.part1_2.part2;

import java.io.*;
import java.util.*;

class IcoTe_GameDevelopment {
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
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        return a;
    }

    static int[][] matrix(int n, int m) throws IOException {
        int[][] a = new int[n][];
        for (int i = 0; i < n; i++) a[i] = ints(m);
        return a;
    }

    static class Input {
        final BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer tokens;

        String next() throws IOException {
            while (tokens == null || !tokens.hasMoreTokens()) {
                String line = reader.readLine();
                if (line == null) return null;
                tokens = new StringTokenizer(line);
            }
            return tokens.nextToken();
        }

        int nextInt() throws IOException {
            return Integer.parseInt(next());
        }

        long nextLong() throws IOException {
            return Long.parseLong(next());
        }

        String line() throws IOException {
            tokens = null;
            return reader.readLine();
        }
    }

    static void solve() throws Exception {
        int n = in.nextInt(),
                m = in.nextInt(),
                r = in.nextInt(),
                c = in.nextInt(),
                d = in.nextInt();
        int[][] a = matrix(n, m);
        boolean[][] seen = new boolean[n][m];
        seen[r][c] = true;
        int count = 1;
        while (true) {
            boolean moved = false;
            for (int i = 0; i < 4; i++) {
                d = (d + 3) % 4;
                int nr = r + DR[d], nc = c + DC[d];
                if (nr >= 0 && nr < n && nc >= 0 && nc < m && a[nr][nc] == 0 && !seen[nr][nc]) {
                    r = nr;
                    c = nc;
                    seen[r][c] = true;
                    count++;
                    moved = true;
                    break;
                }
            }
            if (moved) continue;
            int nr = r - DR[d], nc = c - DC[d];
            if (nr < 0 || nr >= n || nc < 0 || nc >= m || a[nr][nc] == 1) break;
            r = nr;
            c = nc;
        }
        println(count);
    }
}
