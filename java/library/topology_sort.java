// 원본: python/library/topology_sort.py

package library;

import java.io.*;
import java.util.*;

class Library_topology_sort {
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

    static void solve() throws Exception {
        int n = in.nextInt(), m = in.nextInt();
        List<List<Integer>> list = new ArrayList<>();
        for (int i = 0; i <= n; i++) list.add(new ArrayList<>());
        while (m-- > 0) list.get(in.nextInt()).add(in.nextInt());
        int[][] g = new int[n + 1][];
        for (int i = 0; i <= n; i++)
            g[i] = list.get(i).stream().mapToInt(Integer::intValue).toArray();
        List<Integer> order = topologicalSort(g);
        if (order != null) for (int x : order) out.append(x).append(' ');
    }

    // 정점 1~N. 사이클이 있으면 null. O(V+E).
    static List<Integer> topologicalSort(int[][] g) {
        int[] degree = new int[g.length];
        for (int u = 1; u < g.length; u++) for (int v : g[u]) degree[v]++;
        ArrayDeque<Integer> q = new ArrayDeque<>();
        for (int u = 1; u < g.length; u++) if (degree[u] == 0) q.add(u);
        List<Integer> order = new ArrayList<>();
        while (!q.isEmpty()) {
            int u = q.remove();
            order.add(u);
            for (int v : g[u]) if (--degree[v] == 0) q.add(v);
        }
        return order.size() == g.length - 1 ? order : null;
    }
}
