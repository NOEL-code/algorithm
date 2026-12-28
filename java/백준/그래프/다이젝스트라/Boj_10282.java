// 원본: python/백준/그래프/다이젝스트라/10282 해킹.py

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

public class Boj_10282 {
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
        int t = in.nextInt();
        while (t-- > 0) {
            int n = in.nextInt(), m = in.nextInt(), start = in.nextInt();
            List<List<int[]>> g = graph(n + 1);
            while (m-- > 0) {
                int a = in.nextInt(), b = in.nextInt(), s = in.nextInt();
                g.get(b).add(new int[] {a, s});
            }
            long[] d = dijkstra(g, start);
            int count = 0;
            long time = 0;
            for (int i = 1; i <= n; i++) {
                if (d[i] != INF) {
                    count++;
                    time = Math.max(time, d[i]);
                }
            }
            println(count + " " + time);
        }
    }
}
