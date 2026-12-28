// 원본: python/백준/백트래킹/15649 N과 M (1).py

package 백준.백트래킹;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Boj_15649 {
    static final Input in = new Input();
    static final StringBuilder out = new StringBuilder();

    public static void main(String[] args) throws Exception {
        solve();
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));
        writer.write(out.toString());
        writer.flush();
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
        n = in.nextInt();
        m = in.nextInt();
        values = new int[n];
        for (int i = 0; i < n; i++) {
            values[i] = i + 1;
        }
        path = new int[m];
        used = new boolean[n];
        enumerate(0, 0);
    }

    static int n, m;
    static int[] values, path;
    static boolean[] used;

    static void enumerate(int depth, int start) {
        if (depth == m) {
            for (int x : path) {
                out.append(x).append(' ');
            }
            out.append('\n');
            return;
        }
        Integer last = null;
        for (int i = 0; i < n; i++) {
            if (used[i] || (last != null && last == values[i])) {
                continue;
            }
            last = values[i];
            used[i] = true;
            path[depth] = values[i];
            enumerate(depth + 1, 0);
            used[i] = false;
        }
    }
}
