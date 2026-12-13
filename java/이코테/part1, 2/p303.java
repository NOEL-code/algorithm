// 원본: python/이코테/part1, 2/p303.py

package 이코테.part1_2;

import java.io.*;
import java.util.*;

class IcoTe_p303 {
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

    static List<List<int[]>> graph(int n) {
        List<List<int[]>> g = new ArrayList<>();
        for (int i = 0; i < n; i++) g.add(new ArrayList<>());
        return g;
    }

    static void solve() throws Exception {
        int n = in.nextInt();
        int[] indegree = new int[n + 1], time = new int[n + 1], result = new int[n + 1];
        List<List<int[]>> g = graph(n + 1);
        for (int i = 1; i <= n; i++) {
            time[i] = in.nextInt();
            int p;
            while ((p = in.nextInt()) != -1) {
                g.get(p).add(new int[] {i});
                indegree[i]++;
            }
        }
        ArrayDeque<Integer> q = new ArrayDeque<>();
        for (int i = 1; i <= n; i++) {
            result[i] = time[i];
            if (indegree[i] == 0) q.add(i);
        }
        while (!q.isEmpty()) {
            int u = q.remove();
            for (int[] e : g.get(u)) {
                int v = e[0];
                result[v] = Math.max(result[v], result[u] + time[v]);
                if (--indegree[v] == 0) q.add(v);
            }
        }
        for (int i = 1; i <= n; i++) println(result[i]);
    }
}
