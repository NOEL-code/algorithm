// 원본: python/백준/백트래킹/15663 N과 M (9).py

package 백준.백트래킹;

import java.io.*;
import java.util.*;

public class Boj_15663 {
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
        n = in.nextInt();
        m = in.nextInt();
        values = ints(n);
        Arrays.sort(values);
        path = new int[m];
        used = new boolean[n];
        enumerate(0, 0);
    }

    static int n, m;
    static int[] values, path;
    static boolean[] used;

    static void enumerate(int depth, int start) {
        if (depth == m) {
            for (int x : path) out.append(x).append(' ');
            out.append('\n');
            return;
        }
        Integer last = null;
        for (int i = 0; i < n; i++) {
            if (used[i] || (last != null && last == values[i])) continue;
            last = values[i];
            used[i] = true;
            path[depth] = values[i];
            enumerate(depth + 1, 0);
            used[i] = false;
        }
    }
}
