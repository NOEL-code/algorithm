// 원본: python/백준/그래프/BFS/7569 토마토.py

package 백준.그래프.BFS;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.StringTokenizer;

public class Boj_7569 {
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

    static void solve() throws Exception {
        int m = in.nextInt(), n = in.nextInt(), h = in.nextInt(), total = n * m * h;
        int[] a = ints(total), d = new int[total];
        ArrayDeque<Integer> q = new ArrayDeque<>();
        int remaining = 0, ans = 0;
        for (int i = 0; i < total; i++) {
            if (a[i] == 1) {
                q.add(i);
            }
            if (a[i] == 0) {
                remaining++;
            }
        }
        while (!q.isEmpty()) {
            int u = q.remove(), z = u / (n * m), r = u / m % n, c = u % m;
            int[] next = {c > 0 ? u - 1 : -1, c + 1 < m ? u + 1 : -1, r > 0 ? u - m : -1,
                r + 1 < n ? u + m : -1, z > 0 ? u - n * m : -1, z + 1 < h ? u + n * m : -1};
            for (int v : next) {
                if (v >= 0 && a[v] == 0) {
                    a[v] = 1;
                    remaining--;
                    d[v] = d[u] + 1;
                    ans = Math.max(ans, d[v]);
                    q.add(v);
                }
            }
        }
        println(remaining == 0 ? ans : -1);
    }
}
