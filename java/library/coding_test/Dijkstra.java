// 원본: python/library/coding_test/dijkstra.py

package library.coding_test;

import java.io.*;
import java.util.*;

class CodingTest_dijkstra {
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

    static long[] dijkstra(List<List<int[]>> g, int start) {
        long[] d = new long[g.size()];
        Arrays.fill(d, INF);
        d[start] = 0;
        PriorityQueue<long[]> q = new PriorityQueue<>(Comparator.comparingLong(a -> a[0]));
        q.add(new long[] {0, start});
        while (!q.isEmpty()) {
            long[] cur = q.poll();
            int u = (int) cur[1];
            if (cur[0] != d[u]) continue;
            for (int[] e : g.get(u))
                if (d[e[0]] > d[u] + e[1]) {
                    d[e[0]] = d[u] + e[1];
                    q.add(new long[] {d[e[0]], e[0]});
                }
        }
        return d;
    }

    static void solve() throws Exception {
        List<List<int[]>> g = graph(6);
        g.get(1).add(new int[] {2, 2});
        g.get(1).add(new int[] {3, 5});
        g.get(2).add(new int[] {3, 1});
        g.get(2).add(new int[] {4, 4});
        g.get(3).add(new int[] {4, 1});
        long[] d = dijkstra(g, 1);
        out.append('[');
        for (int i = 1; i < d.length; i++) {
            if (i > 1) out.append(", ");
            out.append(d[i] == INF ? "inf" : d[i]);
        }
        out.append("]\n");
    }
}
