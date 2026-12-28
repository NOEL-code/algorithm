// 원본: python/백준/그래프/BFS/12851 숨바꼭질 2.py

package 백준.그래프.BFS;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Boj_12851 {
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

    static void solve() throws Exception {
        int start = in.nextInt(), end = in.nextInt(), limit = 100000;
        int[] d = new int[limit + 1];
        long[] ways = new long[limit + 1];
        Arrays.fill(d, Integer.MAX_VALUE);
        d[start] = 0;
        ways[start] = 1;
        ArrayDeque<Integer> q = new ArrayDeque<>();
        q.add(start);
        while (!q.isEmpty()) {
            int u = q.removeFirst();
            int[] next = {u * 2, u - 1, u + 1};
            for (int i = 0; i < 3; i++) {
                int v = next[i], cost = 1;
                if (v < 0 || v > limit) {
                    continue;
                }
                if (d[v] > d[u] + cost) {
                    d[v] = d[u] + cost;
                    ways[v] = ways[u];
                    if (cost == 0) {
                        q.addFirst(v);
                    } else {
                        q.addLast(v);
                    }
                } else if (d[v] == d[u] + cost) {
                    ways[v] += ways[u];
                }
            }
        }
        println(d[end]);
        println(ways[end]);
    }
}
