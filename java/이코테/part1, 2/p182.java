// 원본: python/이코테/part1, 2/p182.py

package 이코테.part1_2;

import java.io.*;
import java.util.*;

class IcoTe_p182 {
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
        int n = in.nextInt(), k = in.nextInt();
        int[] a = ints(n), b = ints(n);
        Arrays.sort(a);
        Arrays.sort(b);
        for (int i = 0; i < k && i < n; i++) {
            if (a[i] >= b[n - 1 - i]) break;
            a[i] = b[n - 1 - i];
        }
        println(Arrays.stream(a).asLongStream().sum());
    }
}
