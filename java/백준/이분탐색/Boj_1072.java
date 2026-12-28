// 원본: python/백준/이분탐색/1072 게임.py

package 백준.이분탐색;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Boj_1072 {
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

        long nextLong() throws IOException {
            return Long.parseLong(next());
        }
    }

    static void solve() throws Exception {
        long x = in.nextLong(), y = in.nextLong(), z = y * 100 / x;
        if (z >= 99) {
            println(-1);
            return;
        }
        long l = 1, r = 1000000000L;
        while (l < r) {
            long mid = (l + r) / 2;
            if ((y + mid) * 100 / (x + mid) > z) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        println(l);
    }
}
