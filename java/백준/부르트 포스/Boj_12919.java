// 원본: python/백준/부르트 포스/12919 A와 B2.py

package 백준.부르트_포스;

import java.io.*;
import java.util.*;

public class Boj_12919 {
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
        String s = in.next(), t = in.next();
        println(reduce(s, t) ? 1 : 0);
    }

    static boolean reduce(String s, String t) {
        if (t.length() == s.length()) return s.equals(t);
        if (t.endsWith("A") && reduce(s, t.substring(0, t.length() - 1))) return true;
        return t.startsWith("B")
                && reduce(s, new StringBuilder(t.substring(1)).reverse().toString());
    }
}
