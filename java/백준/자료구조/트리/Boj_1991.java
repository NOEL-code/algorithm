// 원본: python/백준/자료구조/트리/1991 트리 순회.py

package 백준.자료구조.트리;

import java.io.*;
import java.util.*;

public class Boj_1991 {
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
        int n = in.nextInt();
        children = new int[26][2];
        for (int[] row : children) Arrays.fill(row, -1);
        while (n-- > 0) {
            int root = in.next().charAt(0) - 'A';
            for (int j = 0; j < 2; j++) {
                char c = in.next().charAt(0);
                children[root][j] = c == '.' ? -1 : c - 'A';
            }
        }
        for (int mode = 0; mode < 3; mode++) {
            traverse(0, mode);
            out.append('\n');
        }
    }

    static int[][] children;

    static void traverse(int u, int mode) {
        if (u == -1) return;
        if (mode == 0) out.append((char) ('A' + u));
        traverse(children[u][0], mode);
        if (mode == 1) out.append((char) ('A' + u));
        traverse(children[u][1], mode);
        if (mode == 2) out.append((char) ('A' + u));
    }
}
