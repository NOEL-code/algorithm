// 원본: python/백준/그래프/BFS/11725 트리의 부모 찾기.py

package 백준.그래프.BFS;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Boj_11725 {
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
        int n = in.nextInt();
        List<List<int[]>> g = graph(n + 1);
        for (int i = 1; i < n; i++) {
            int a = in.nextInt(), b = in.nextInt();
            g.get(a).add(new int[] {b});
            g.get(b).add(new int[] {a});
        }
        int[] p = new int[n + 1];
        p[1] = -1;
        ArrayDeque<Integer> q = new ArrayDeque<>();
        q.add(1);
        while (!q.isEmpty()) {
            int u = q.remove();
            for (int[] e : g.get(u)) {
                if (p[e[0]] == 0) {
                    p[e[0]] = u;
                    q.add(e[0]);
                }
            }
        }
        for (int i = 2; i <= n; i++) {
            println(p[i]);
        }
    }
}
