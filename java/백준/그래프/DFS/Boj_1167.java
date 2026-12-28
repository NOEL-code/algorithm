// 원본: python/백준/그래프/DFS/1167 트리의 지름.py

package 백준.그래프.DFS;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

public class Boj_1167 {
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
        int n = in.nextInt();
        List<List<int[]>> g = graph(n + 1);
        for (int i = 0; i < n; i++) {
            int a = in.nextInt(), b;
            while ((b = in.nextInt()) != -1) {
                int w = in.nextInt();
                g.get(a).add(new int[] {b, w});
            }
        }
        long[] first = farthest(g, 1), second = farthest(g, (int) first[0]);
        println(second[1]);
    }

    static long[] farthest(List<List<int[]>> g, int start) {
        long[] d = new long[g.size()];
        Arrays.fill(d, -1);
        d[start] = 0;
        ArrayDeque<Integer> q = new ArrayDeque<>();
        q.add(start);
        int best = start;
        while (!q.isEmpty()) {
            int u = q.remove();
            if (d[u] > d[best]) {
                best = u;
            }
            for (int[] e : g.get(u)) {
                if (d[e[0]] < 0) {
                    d[e[0]] = d[u] + e[1];
                    q.add(e[0]);
                }
            }
        }
        return new long[] {best, d[best]};
    }
}
