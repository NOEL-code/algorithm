// 원본: python/백준/그래프/BFS/5014 스타트링크.py

package 백준.그래프.BFS;

import java.io.*;
import java.util.*;

public class Boj_5014 {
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
        int f = in.nextInt(),
                s = in.nextInt(),
                g = in.nextInt(),
                up = in.nextInt(),
                down = in.nextInt();
        int[] d = new int[f + 1];
        Arrays.fill(d, -1);
        ArrayDeque<Integer> q = new ArrayDeque<>();
        q.add(s);
        d[s] = 0;
        while (!q.isEmpty()) {
            int u = q.remove();
            for (int v : new int[] {u + up, u - down})
                if (v >= 1 && v <= f && d[v] < 0) {
                    d[v] = d[u] + 1;
                    q.add(v);
                }
        }
        println(d[g] < 0 ? "use the stairs" : d[g]);
    }
}
