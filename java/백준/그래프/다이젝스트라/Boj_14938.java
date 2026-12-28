// 원본: python/백준/그래프/다이젝스트라/14938 서강그라운드.py

package 백준.그래프.다이젝스트라;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Boj_14938 {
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

    static int[] ints(int n) throws IOException {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = in.nextInt();
        }
        return a;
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

    static long[] dijkstra(List<List<int[]>> g, int start) {
        long[] d = new long[g.size()];
        Arrays.fill(d, INF);
        d[start] = 0;
        PriorityQueue<long[]> q = new PriorityQueue<>(Comparator.comparingLong(a -> a[0]));
        q.add(new long[] {0, start});
        while (!q.isEmpty()) {
            long[] cur = q.poll();
            int u = (int) cur[1];
            if (cur[0] != d[u]) {
                continue;
            }
            for (int[] e : g.get(u)) {
                if (d[e[0]] > d[u] + e[1]) {
                    d[e[0]] = d[u] + e[1];
                    q.add(new long[] {d[e[0]], e[0]});
                }
            }
        }
        return d;
    }

    static void solve() throws Exception {
        int n = in.nextInt(), range = in.nextInt(), m = in.nextInt();
        int[] items = ints(n);
        List<List<int[]>> g = graph(n + 1);
        while (m-- > 0) {
            int a = in.nextInt(), b = in.nextInt(), w = in.nextInt();
            g.get(a).add(new int[] {b, w});
            g.get(b).add(new int[] {a, w});
        }
        int ans = 0;
        for (int s = 1; s <= n; s++) {
            long[] d = dijkstra(g, s);
            int sum = 0;
            for (int i = 1; i <= n; i++) {
                if (d[i] <= range) {
                    sum += items[i - 1];
                }
            }
            ans = Math.max(ans, sum);
        }
        println(ans);
    }
}
