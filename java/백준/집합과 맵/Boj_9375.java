// 원본: python/백준/집합과 맵/9375 패션왕 신해빈.py

package 백준.집합과_맵;

import java.io.*;
import java.util.*;

public class Boj_9375 {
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
        int t = in.nextInt();
        while (t-- > 0) {
            int n = in.nextInt();
            Map<String, Integer> m = new HashMap<>();
            while (n-- > 0) {
                in.next();
                m.merge(in.next(), 1, Integer::sum);
            }
            int ans = 1;
            for (int count : m.values()) ans *= count + 1;
            println(ans - 1);
        }
    }
}
