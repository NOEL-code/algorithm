// 원본: python/백준/그래프/밸만-포드/1865 웜홀.py

package 백준.그래프.밸만_포드;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Boj_1865 {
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

    static void solve() throws Exception {
        int tests = in.nextInt();
        while (tests-- > 0) {
            int n = in.nextInt(), m = in.nextInt();
            int w = in.nextInt();
            List<int[]> edges = new ArrayList<>();
            while (m-- > 0) {
                int a = in.nextInt(), b = in.nextInt(), cost = in.nextInt();
                edges.add(new int[] {a, b, cost});
                edges.add(new int[] {b, a, cost});
            }
            while (w-- > 0) {
                edges.add(new int[] {in.nextInt(), in.nextInt(), -in.nextInt()});
            }
            long[] d = new long[n + 1];
            boolean cycle = false;
            for (int i = 1; i <= n; i++) {
                boolean changed = false;
                for (int[] e : edges) {
                    if (d[e[0]] != INF && d[e[1]] > d[e[0]] + e[2]) {
                        d[e[1]] = d[e[0]] + e[2];
                        changed = true;
                        if (i == n) {
                            cycle = true;
                        }
                    }
                }
                if (!changed) {
                    break;
                }
            }
            println(cycle ? "YES" : "NO");
        }
    }
}
