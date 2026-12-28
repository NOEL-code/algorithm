// 원본: python/백준/다이나믹 프로그래밍/2096 내려가기.py

package 백준.다이나믹_프로그래밍;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Boj_2096 {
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
        int n = in.nextInt();
        int[] hi = new int[3], lo = new int[3];
        while (n-- > 0) {
            int[] a = ints(3), h = new int[3], l = new int[3];
            for (int i = 0; i < 3; i++) {
                h[i] = Integer.MIN_VALUE;
                l[i] = Integer.MAX_VALUE;
                for (int j = Math.max(0, i - 1); j <= Math.min(2, i + 1); j++) {
                    h[i] = Math.max(h[i], hi[j] + a[i]);
                    l[i] = Math.min(l[i], lo[j] + a[i]);
                }
            }
            hi = h;
            lo = l;
        }
        println(Arrays.stream(hi).max().getAsInt() + " " + Arrays.stream(lo).min().getAsInt());
    }
}
