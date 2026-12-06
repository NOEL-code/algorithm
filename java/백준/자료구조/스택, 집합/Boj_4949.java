// 원본: python/백준/자료구조/스택, 집합/4949 균형잡힌 세상.py

package 백준.자료구조.스택_집합;

import java.io.*;
import java.util.*;

public class Boj_4949 {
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
        String line;
        while ((line = in.line()) != null && !line.equals(".")) {
            ArrayDeque<Character> s = new ArrayDeque<>();
            boolean ok = true;
            for (char c : line.toCharArray()) {
                if (c == '(' || c == '[') s.push(c);
                else if (c == ')' || c == ']') {
                    if (s.isEmpty() || s.pop() != (c == ')' ? '(' : '[')) {
                        ok = false;
                        break;
                    }
                }
            }
            println(ok && s.isEmpty() ? "yes" : "no");
        }
    }
}
