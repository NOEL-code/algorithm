// 원본: python/백준/구현/14499 주사위 굴리기.py

package 백준.구현;

import java.io.*;
import java.util.*;

public class Boj_14499 {
    static final Input in = new Input();
    static final StringBuilder out = new StringBuilder();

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
                k = in.nextInt();
        int[][] a = matrix(n, m);
        int[] dice = new int[6], dr = {0, 0, 0, -1, 1}, dc = {0, 1, -1, 0, 0};
        while (k-- > 0) {
            int cmd = in.nextInt(), nr = r + dr[cmd], nc = c + dc[cmd];
            if (nr < 0 || nr >= n || nc < 0 || nc >= m) continue;
            r = nr;
            c = nc;
            int t = dice[0],
                    b = dice[1],
                    north = dice[2],
                    south = dice[3],
                    west = dice[4],
                    east = dice[5];
            switch (cmd) {
                case 1:
                    dice = new int[] {west, east, north, south, b, t};
                    break;
                case 2:
                    dice = new int[] {east, west, north, south, t, b};
                    break;
                case 3:
                    dice = new int[] {south, north, t, b, west, east};
                    break;
                case 4:
                    dice = new int[] {north, south, b, t, west, east};
            }
            if (a[r][c] == 0) a[r][c] = dice[1];
            else {
                dice[1] = a[r][c];
                a[r][c] = 0;
            }
            println(dice[0]);
        }
    }
}
