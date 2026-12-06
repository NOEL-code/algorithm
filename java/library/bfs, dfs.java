// 원본: python/library/bfs, dfs.py

package library;

import java.io.*;
import java.util.*;

class Library_bfs_dfs {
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
        int[][] g = {{}, {2, 3, 8}, {1, 7}, {1, 4, 5}, {3, 5}, {3, 4}, {7}, {2, 6, 8}, {1, 7}};
        out.append("BFS: ");
        boolean[] seen = new boolean[g.length];
        ArrayDeque<Integer> q = new ArrayDeque<>();
        q.add(1);
        seen[1] = true;
        while (!q.isEmpty()) {
            int u = q.remove();
            out.append(u).append(' ');
            for (int v : g[u])
                if (!seen[v]) {
                    seen[v] = true;
                    q.add(v);
                }
        }
        out.append("\nDFS: ");
        for (int v : dfsRecursive(g, 1)) out.append(v).append(' ');
        out.append('\n');
    }

    // 정점 1~N. 스택 버전은 깊은 그래프에서도 재귀 스택을 쓰지 않습니다.
    static List<Integer> dfsRecursive(int[][] g, int start) {
        List<Integer> order = new ArrayList<>();
        visit(g, start, new boolean[g.length], order);
        return order;
    }

    static void visit(int[][] g, int u, boolean[] seen, List<Integer> order) {
        seen[u] = true;
        order.add(u);
        for (int v : g[u]) if (!seen[v]) visit(g, v, seen, order);
    }

    static List<Integer> dfsStack(int[][] g, int start) {
        List<Integer> order = new ArrayList<>();
        boolean[] seen = new boolean[g.length];
        ArrayDeque<Integer> s = new ArrayDeque<>();
        s.push(start);
        while (!s.isEmpty()) {
            int u = s.pop();
            if (seen[u]) continue;
            seen[u] = true;
            order.add(u);
            for (int i = g[u].length - 1; i >= 0; i--) if (!seen[g[u][i]]) s.push(g[u][i]);
        }
        return order;
    }

    static int countComponents(int[][] g) {
        boolean[] seen = new boolean[g.length];
        int count = 0;
        for (int u = 1; u < g.length; u++)
            if (!seen[u]) {
                count++;
                ArrayDeque<Integer> s = new ArrayDeque<>();
                s.push(u);
                seen[u] = true;
                while (!s.isEmpty()) {
                    int v = s.pop();
                    for (int w : g[v])
                        if (!seen[w]) {
                            seen[w] = true;
                            s.push(w);
                        }
                }
            }
        return count;
    }
}
