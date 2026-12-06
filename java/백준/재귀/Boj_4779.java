// 원본: python/백준/재귀/4779 칸토어 집합.py

package 백준.재귀;

import java.io.*;
import java.util.*;

public class Boj_4779 {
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
        String token;
        while ((token = in.next()) != null) {
            int n = Integer.parseInt(token), len = 1;
            for (int i = 0; i < n; i++) len *= 3;
            char[] a = new char[len];
            Arrays.fill(a, '-');
            cantor(a, 0, len);
            println(new String(a));
        }
    }

    static void cantor(char[] a, int start, int len) {
        if (len == 1) return;
        int t = len / 3;
        Arrays.fill(a, start + t, start + 2 * t, ' ');
        cantor(a, start, t);
        cantor(a, start + 2 * t, t);
    }
}
