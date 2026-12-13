// 원본: python/library/dijkstra.py

package library;

import java.io.*;
import java.util.*;

class Library_dijkstra {
    static final Input in = new Input();
    static final StringBuilder out = new StringBuilder();
    static final long INF = Long.MAX_VALUE / 4;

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

    static List<List<int[]>> graph(int n) {
        List<List<int[]>> g = new ArrayList<>();
        for (int i = 0; i < n; i++) g.add(new ArrayList<>());
        return g;
    }

    static void solve() throws Exception {
        int n = in.nextInt(), m = in.nextInt(), start = in.nextInt();
        List<List<int[]>> g = graph(n + 1);
        while (m-- > 0) {
            int a = in.nextInt(), b = in.nextInt(), w = in.nextInt();
            g.get(a).add(new int[] {b, w});
        }
        long[] d = dijkstraBasic(g, start);
        for (int i = 1; i <= n; i++) println(d[i] == INF ? "INFINITY" : d[i]);
    }

    static long[] dijkstraBasic(List<List<int[]>> g, int start) {
        int n = g.size();
        long[] d = new long[n];
        Arrays.fill(d, INF);
        d[start] = 0;
        boolean[] seen = new boolean[n];
        for (int i = 0; i < n; i++) {
            int u = -1;
            for (int v = 1; v < n; v++) if (!seen[v] && (u < 0 || d[v] < d[u])) u = v;
            if (u < 0 || d[u] == INF) break;
            seen[u] = true;
            for (int[] e : g.get(u)) d[e[0]] = Math.min(d[e[0]], d[u] + e[1]);
        }
        return d;
    }
}
