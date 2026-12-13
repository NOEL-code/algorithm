// 원본: python/이코테/part1, 2/p273.py

package 이코테.part1_2;

import java.io.*;
import java.util.*;

class IcoTe_p273 {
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
        int n = in.nextInt(), m = in.nextInt();
        int[] p = new int[n + 1];
        for (int i = 1; i <= n; i++) p[i] = i;
        while (m-- > 0) {
            int a = find(p, in.nextInt()), b = find(p, in.nextInt());
            p[Math.max(a, b)] = Math.min(a, b);
        }
        out.append("각 원소가 속한 집합 ");
        for (int i = 1; i <= n; i++) out.append(find(p, i)).append(' ');
        out.append("\n부모 테이블:  ");
        for (int i = 1; i <= n; i++) out.append(p[i]).append(' ');
    }

    static int find(int[] p, int x) {
        if (p[x] != x) p[x] = find(p, p[x]);
        return p[x];
    }
}
