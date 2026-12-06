// 원본: python/library/coding_test/topological_sort.py

package library.coding_test;

import java.io.*;
import java.util.*;

class CodingTest_topological_sort {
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
        println(topologicalSort(new int[][] {{}, {3}, {3}, {4}, {}}));
        println(topologicalSort(new int[][] {{}, {2}, {1}}));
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
