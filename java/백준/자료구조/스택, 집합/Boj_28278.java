// 원본: python/백준/자료구조/스택, 집합/28276 스택2.py

package 백준.자료구조.스택_집합;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.StringTokenizer;

public class Boj_28278 {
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

        int nextInt() throws IOException {
            return Integer.parseInt(next());
        }
    }

    static void solve() throws Exception {
        int n = in.nextInt();
        ArrayDeque<Integer> s = new ArrayDeque<>();
        while (n-- > 0) {
            int cmd = in.nextInt();
            switch (cmd) {
                case 1:
                    s.push(in.nextInt());
                    break;
                case 2:
                    println(s.isEmpty() ? -1 : s.pop());
                    break;
                case 3:
                    println(s.size());
                    break;
                case 4:
                    println(s.isEmpty() ? 1 : 0);
                    break;
                case 5:
                    println(s.isEmpty() ? -1 : s.peek());
            }
        }
    }
}
