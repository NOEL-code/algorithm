// 원본: python/백준/부르트 포스/19532 수학은 비대면강의입니다.py

package 백준.부르트_포스;

import java.io.*;
import java.util.*;

public class Boj_19532 {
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
        long a = in.nextLong(),
                b = in.nextLong(),
                c = in.nextLong(),
                d = in.nextLong(),
                e = in.nextLong(),
                f = in.nextLong();
        long det = a * e - b * d;
        println((c * e - b * f) / det + " " + (a * f - c * d) / det);
    }
}
