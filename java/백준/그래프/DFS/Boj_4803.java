// 원본: python/백준/그래프/DFS/4803 트리.py

package 백준.그래프.DFS;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Boj_4803 {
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

    static List<List<int[]>> graph(int n) {
        List<List<int[]>> g = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            g.add(new ArrayList<>());
        }
        return g;
    }

    static void solve() throws Exception {
        int caseNo = 0;
        while (true) {
            int n = in.nextInt(), m = in.nextInt();
            if (n == 0 && m == 0) {
                break;
            }
            List<List<int[]>> g = graph(n + 1);
            while (m-- > 0) {
                int a = in.nextInt(), b = in.nextInt();
                g.get(a).add(new int[] {b});
                g.get(b).add(new int[] {a});
            }
            boolean[] seen = new boolean[n + 1];
            int trees = 0;
            for (int i = 1; i <= n; i++) {
                if (!seen[i]) {
                    int nodes = 0, degree = 0;
                    ArrayDeque<Integer> q = new ArrayDeque<>();
                    q.add(i);
                    seen[i] = true;
                    while (!q.isEmpty()) {
                        int u = q.remove();
                        nodes++;
                        degree += g.get(u).size();
                        for (int[] e : g.get(u)) {
                            if (!seen[e[0]]) {
                                seen[e[0]] = true;
                                q.add(e[0]);
                            }
                        }
                    }
                    if (degree == 2 * (nodes - 1)) {
                        trees++;
                    }
                }
            }
            println("Case " + (++caseNo) + ": "
                + (trees == 0        ? "No trees."
                        : trees == 1 ? "There is one tree."
                                     : "A forest of " + trees + " trees."));
        }
    }
}
