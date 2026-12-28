// 원본: python/백준/그래프/1260 DFS와 BFS.py

package 백준.그래프;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.StringTokenizer;

public class Boj_1260 {
    static final Input in = new Input();
    static final StringBuilder out = new StringBuilder();

    public static void main(String[] args) throws Exception {
        solve();
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));
        writer.write(out.toString());
        writer.flush();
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
        int n = in.nextInt(), m = in.nextInt(), start = in.nextInt();
        List<List<int[]>> g = graph(n + 1);
        while (m-- > 0) {
            int a = in.nextInt(), b = in.nextInt();
            g.get(a).add(new int[] {b});
            g.get(b).add(new int[] {a});
        }
        for (List<int[]> edges : g) {
            edges.sort(Comparator.comparingInt(e -> e[0]));
        }
        boolean[] seen = new boolean[n + 1];
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        stack.push(start);
        while (!stack.isEmpty()) {
            int u = stack.pop();
            if (seen[u]) {
                continue;
            }
            seen[u] = true;
            out.append(u).append(' ');
            List<int[]> edges = g.get(u);
            for (int i = edges.size() - 1; i >= 0; i--) {
                if (!seen[edges.get(i)[0]]) {
                    stack.push(edges.get(i)[0]);
                }
            }
        }
        out.append('\n');
        Arrays.fill(seen, false);
        ArrayDeque<Integer> q = new ArrayDeque<>();
        q.add(start);
        seen[start] = true;
        while (!q.isEmpty()) {
            int u = q.remove();
            out.append(u).append(' ');
            for (int[] e : g.get(u)) {
                if (!seen[e[0]]) {
                    seen[e[0]] = true;
                    q.add(e[0]);
                }
            }
        }
    }
}
