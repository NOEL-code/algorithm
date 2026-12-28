// 원본: python/백준/자료구조/힙/7662 이중 우선순위 큐.py

package 백준.자료구조.힙;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;
import java.util.TreeMap;

public class Boj_7662 {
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
        int t = in.nextInt();
        while (t-- > 0) {
            int n = in.nextInt();
            TreeMap<Integer, Integer> m = new TreeMap<>();
            while (n-- > 0) {
                String cmd = in.next();
                int x = in.nextInt();
                if (cmd.equals("I")) {
                    m.merge(x, 1, Integer::sum);
                } else if (!m.isEmpty()) {
                    int key = x == 1 ? m.lastKey() : m.firstKey();
                    if (m.get(key) == 1) {
                        m.remove(key);
                    } else {
                        m.put(key, m.get(key) - 1);
                    }
                }
            }
            println(m.isEmpty() ? "EMPTY" : m.lastKey() + " " + m.firstKey());
        }
    }
}
