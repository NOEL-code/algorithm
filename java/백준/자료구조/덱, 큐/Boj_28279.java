// 원본: python/백준/자료구조/덱, 큐/28279 덱 2.py

package 백준.자료구조.덱_큐;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.StringTokenizer;

public class Boj_28279 {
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
            int cmd = in.nextInt();
            switch (cmd) {
                case 1:
                    q.addFirst(in.nextInt());
                    break;
                case 2:
                    q.addLast(in.nextInt());
                    break;
                case 3:
                    println(q.isEmpty() ? -1 : q.pollFirst());
                    break;
                case 4:
                    println(q.isEmpty() ? -1 : q.pollLast());
                    break;
                case 5:
                    println(q.size());
                    break;
                case 6:
                    println(q.isEmpty() ? 1 : 0);
                    break;
                case 7:
                    println(q.isEmpty() ? -1 : q.peekFirst());
                    break;
                case 8:
                    println(q.isEmpty() ? -1 : q.peekLast());
            }
        }
    }
}
