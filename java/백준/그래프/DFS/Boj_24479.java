// 원본: python/백준/그래프/DFS/24479 알고리즘 수업 - 깊이 우선 탐식 1.py

package 백준.그래프.DFS;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.StringTokenizer;

public class Boj_24479 {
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
        int n = in.nextInt(), m = in.nextInt(), start = in.nextInt();
        List<List<int[]>> g = graph(n + 1);
        while (m-- > 0) {
            int a = in.nextInt(), b = in.nextInt();
            g.get(a).add(new int[] {b});
            g.get(b).add(new int[] {a});
        }
        for (List<int[]> edges : g) {
            edges.sort(Comparator.comparingInt(e -> e[0]));
        }
        int[] order = new int[n + 1];
        int count = 0;
        ArrayDeque<Integer> s = new ArrayDeque<>();
        s.push(start);
        while (!s.isEmpty()) {
            int u = s.pop();
            if (order[u] != 0) {
                continue;
            }
            order[u] = ++count;
            List<int[]> edges = g.get(u);
            for (int i = edges.size() - 1; i >= 0; i--) {
                if (order[edges.get(i)[0]] == 0) {
                    s.push(edges.get(i)[0]);
                }
            }
        }
        for (int i = 1; i <= n; i++) {
            println(order[i]);
        }
    }
}
