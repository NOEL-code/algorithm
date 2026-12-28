// 원본: python/백준/부르트 포스/18111 마인크래프트.py

package 백준.부르트_포스;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Boj_18111 {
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
        int n = in.nextInt(), m = in.nextInt(), inventory = in.nextInt();
        int[] freq = new int[257];
        for (int i = 0; i < n * m; i++) {
            freq[in.nextInt()]++;
        }
        long best = Long.MAX_VALUE;
        int height = 0;
        for (int h = 0; h <= 256; h++) {
            long take = 0, use = 0;
            for (int v = 0; v <= 256; v++) {
                if (v > h) {
                    take += (long) (v - h) * freq[v];
                } else {
                    use += (long) (h - v) * freq[v];
                }
            }
            if (use <= take + inventory && 2 * take + use <= best) {
                best = 2 * take + use;
                height = h;
            }
        }
        println(best + " " + height);
    }
}
