// 원본: python/library/coding_test/union_find.py

package library.coding_test;

import java.io.*;
import java.util.*;

class CodingTest_union_find {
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

    static class DSU {
        int[] parent, size;

        DSU(int n) {
            parent = new int[n];
            size = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        int find(int x) {
            while (x != parent[x]) {
                parent[x] = parent[parent[x]];
                x = parent[x];
            }
            return x;
        }

        boolean union(int a, int b) {
            a = find(a);
            b = find(b);
            if (a == b) return false;
            if (size[a] < size[b]) {
                int t = a;
                a = b;
                b = t;
            }
            parent[b] = a;
            size[a] += size[b];
            return true;
        }
    }

    static void solve() throws Exception {
        DSU uf = new DSU(5);
        uf.union(1, 2);
        println(uf.find(1) == uf.find(2));
        println(uf.find(1) == uf.find(3));
        println(kruskal(4, new int[][] {{1, 1, 2}, {4, 1, 3}, {2, 2, 3}, {3, 3, 4}}));
    }

    // edges 원소는 {비용, 정점A, 정점B}. 연결 불가능하면 null.
    static Long kruskal(int n, int[][] edges) {
        int[][] sorted = edges.clone();
        Arrays.sort(sorted, Comparator.comparingInt(e -> e[0]));
        DSU uf = new DSU(n + 1);
        long total = 0;
        int selected = 0;
        for (int[] e : sorted)
            if (uf.union(e[1], e[2])) {
                total += e[0];
                if (++selected == n - 1) break;
            }
        return selected == n - 1 ? total : null;
    }
}
