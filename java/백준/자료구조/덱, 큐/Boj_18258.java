// 원본: python/백준/자료구조/덱, 큐/18258 큐 2.py

package 백준.자료구조.덱_큐;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.StringTokenizer;

public class Boj_18258 {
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
        ArrayDeque<Integer> q = new ArrayDeque<>();
        while (n-- > 0) {
            String cmd = in.next();
            switch (cmd) {
                case "push":
                    q.addLast(in.nextInt());
                    break;
                case "pop":
                    println(q.isEmpty() ? -1 : q.pollFirst());
                    break;
                case "size":
                    println(q.size());
                    break;
                case "empty":
                    println(q.isEmpty() ? 1 : 0);
                    break;
                case "front":
                    println(q.isEmpty() ? -1 : q.peekFirst());
                    break;
                case "back":
                    println(q.isEmpty() ? -1 : q.peekLast());
            }
        }
    }
}
