// 원본: python/백준/자료구조/덱, 큐/1021 회전하는 큐.py

package 백준.자료구조.덱_큐;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.LinkedList;
import java.util.StringTokenizer;

public class Boj_1021 {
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
        int n = in.nextInt(), m = in.nextInt(), ans = 0;
        LinkedList<Integer> q = new LinkedList<>();
        for (int i = 1; i <= n; i++) {
            q.add(i);
        }
        while (m-- > 0) {
            int target = in.nextInt(), pos = q.indexOf(target);
            if (pos <= q.size() / 2) {
                ans += pos;
                while (q.getFirst() != target) {
                    q.addLast(q.removeFirst());
                }
            } else {
                ans += q.size() - pos;
                while (q.getFirst() != target) {
                    q.addFirst(q.removeLast());
                }
            }
            q.removeFirst();
        }
        println(ans);
    }
}
