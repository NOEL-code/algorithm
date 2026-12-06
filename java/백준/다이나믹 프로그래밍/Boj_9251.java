// 원본: python/백준/다이나믹 프로그래밍/9251 LCS.py

package 백준.다이나믹_프로그래밍;

import java.io.*;
import java.util.*;

public class Boj_9251 {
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
        String a = in.next(), b = in.next();
        int[] d = new int[b.length() + 1];
        for (int i = 0; i < a.length(); i++) {
            int prev = 0;
            for (int j = 1; j <= b.length(); j++) {
                int old = d[j];
                d[j] = a.charAt(i) == b.charAt(j - 1) ? prev + 1 : Math.max(d[j], d[j - 1]);
                prev = old;
            }
        }
        println(d[b.length()]);
    }
}
