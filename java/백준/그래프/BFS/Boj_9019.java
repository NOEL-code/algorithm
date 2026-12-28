// 원본: python/백준/그래프/BFS/9019 DSLR.py

package 백준.그래프.BFS;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Boj_9019 {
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
            int a = in.nextInt(), b = in.nextInt();
            int[] parent = new int[10000];
            char[] op = new char[10000];
            Arrays.fill(parent, -1);
            parent[a] = a;
            ArrayDeque<Integer> q = new ArrayDeque<>();
            q.add(a);
            while (!q.isEmpty() && parent[b] == -1) {
                int u = q.remove();
                int[] vs = {u * 2 % 10000, (u + 9999) % 10000, u % 1000 * 10 + u / 1000,
                    u % 10 * 1000 + u / 10};
                for (int i = 0; i < 4; i++) {
                    if (parent[vs[i]] == -1) {
                        parent[vs[i]] = u;
                        op[vs[i]] = "DSLR".charAt(i);
                        q.add(vs[i]);
                    }
                }
            }
            StringBuilder path = new StringBuilder();
            for (int u = b; u != a; u = parent[u]) {
                path.append(op[u]);
            }
            println(path.reverse());
        }
    }
}
