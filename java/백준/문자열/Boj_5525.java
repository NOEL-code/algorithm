// 원본: python/백준/문자열/5525 IOIOI.py

package 백준.문자열;

import java.io.*;
import java.util.*;

public class Boj_5525 {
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
        int n = in.nextInt(), m = in.nextInt();
        String s = in.next();
        int count = 0, run = 0;
        for (int i = 0; i < m - 2; ) {
            if (s.charAt(i) == 'I' && s.charAt(i + 1) == 'O' && s.charAt(i + 2) == 'I') {
                run++;
                if (run == n) {
                    count++;
                    run--;
                }
                i += 2;
            } else {
                run = 0;
                i++;
            }
        }
        println(count);
    }
}
