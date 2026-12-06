// 원본: python/백준/자료구조/덱, 큐/1406 에디터.py

package 백준.자료구조.덱_큐;

import java.io.*;
import java.util.*;

public class Boj_1406 {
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
        String s = in.line();
        StringBuilder left = new StringBuilder(s), right = new StringBuilder();
        int n = in.nextInt();
        while (n-- > 0) {
            String cmd = in.next();
            switch (cmd) {
                case "L":
                    if (left.length() > 0) {
                        right.append(left.charAt(left.length() - 1));
                        left.setLength(left.length() - 1);
                    }
                    break;
                case "D":
                    if (right.length() > 0) {
                        left.append(right.charAt(right.length() - 1));
                        right.setLength(right.length() - 1);
                    }
                    break;
                case "B":
                    if (left.length() > 0) left.setLength(left.length() - 1);
                    break;
                case "P":
                    left.append(in.next());
            }
        }
        out.append(left).append(right.reverse()).append('\n');
    }
}
