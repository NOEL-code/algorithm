// 원본: python/백준/그리디/2812 크게 만들기.py

package 백준.그리디;

import java.io.*;
import java.util.*;

public class Boj_2812 {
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
        int n = in.nextInt(), k = in.nextInt(), remain = k;
        String s = in.next();
        char[] stack = new char[n];
        int len = 0;
        for (char ch : s.toCharArray()) {
            while (len > 0 && remain > 0 && stack[len - 1] < ch) {
                len--;
                remain--;
            }
            stack[len++] = ch;
        }
        println(new String(stack, 0, n - k));
    }
}
