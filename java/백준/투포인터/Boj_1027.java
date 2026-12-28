// 원본: python/백준/투포인터/1027 고층 건물.py

package 백준.투포인터;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Boj_1027 {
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
        for (int i = 0; i < n; i++) {
            a[i] = in.nextInt();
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
        int n = in.nextInt(), ans = 0;
        int[] h = ints(n), count = new int[n];
        for (int i = 0; i < n; i++) {
            long rise = 0, run = 1;
            boolean first = true;
            for (int j = i + 1; j < n; j++) {
                long dy = (long) h[j] - h[i], dx = j - i;
                if (first || dy * run > rise * dx) {
                    first = false;
                    rise = dy;
                    run = dx;
                    count[i]++;
                    count[j]++;
                }
            }
        }
        for (int c : count) {
            ans = Math.max(ans, c);
        }
        println(ans);
    }
}
