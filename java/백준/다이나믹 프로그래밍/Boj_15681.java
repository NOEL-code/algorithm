// 원본: python/백준/다이나믹 프로그래밍/15681 트리와 쿼리.py

package 백준.다이나믹_프로그래밍;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

public class Boj_15681 {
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

    static List<List<int[]>> graph(int n) {
        List<List<int[]>> g = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            g.add(new ArrayList<>());
        }
        return g;
    }

    static void solve() throws Exception {
        int n = in.nextInt(), root = in.nextInt(), q = in.nextInt();
        List<List<int[]>> g = graph(n + 1);
        for (int i = 1; i < n; i++) {
            int a = in.nextInt(), b = in.nextInt();
            g.get(a).add(new int[] {b});
            g.get(b).add(new int[] {a});
        }
        int[] parent = new int[n + 1], order = new int[n], size = new int[n + 1];
        int count = 1;
        order[0] = root;
        parent[root] = -1;
        for (int i = 0; i < count; i++) {
            for (int[] e : g.get(order[i])) {
                if (e[0] != parent[order[i]]) {
                    parent[e[0]] = order[i];
                    order[count++] = e[0];
                }
            }
        }
        Arrays.fill(size, 1);
        for (int i = n - 1; i > 0; i--) {
            size[parent[order[i]]] += size[order[i]];
        }
        while (q-- > 0) {
            println(size[in.nextInt()]);
        }
    }
}
