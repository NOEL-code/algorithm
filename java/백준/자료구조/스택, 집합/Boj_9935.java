// 원본: python/백준/자료구조/스택, 집합/9935 문자열 폭발.py

package 백준.자료구조.스택_집합;

import java.io.*;
import java.util.*;

public class Boj_9935 {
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
        String s = in.next(), bomb = in.next();
        char[] stack = new char[s.length()];
        int len = 0;
        for (char c : s.toCharArray()) {
            stack[len++] = c;
            if (len >= bomb.length()) {
                boolean match = true;
                for (int j = 0; j < bomb.length(); j++)
                    if (stack[len - bomb.length() + j] != bomb.charAt(j)) {
                        match = false;
                        break;
                    }
                if (match) len -= bomb.length();
            }
        }
        println(len == 0 ? "FRULA" : new String(stack, 0, len));
    }
}
