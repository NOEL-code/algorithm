// 원본: python/백준/투포인터/30804 과일 탕후루.py

package 백준.투포인터;

import java.io.*;
import java.util.*;

public class Boj_30804 {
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
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        return a;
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
        int n = in.nextInt(), l = 0, ans = 0;
        int[] a = ints(n);
        Map<Integer, Integer> f = new HashMap<>();
        for (int r = 0; r < n; r++) {
            f.merge(a[r], 1, Integer::sum);
            while (f.size() > 2) {
                int x = a[l++];
                if (f.get(x) == 1) f.remove(x);
                else f.put(x, f.get(x) - 1);
            }
            ans = Math.max(ans, r - l + 1);
        }
        println(ans);
    }
}
