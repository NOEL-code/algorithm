// 원본: python/백준/집합과 맵/1794 듣보잡.py

package 백준.집합과_맵;

import java.io.*;
import java.util.*;

public class Boj_1764 {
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
        Set<String> a = new HashSet<>();
        while (n-- > 0) a.add(in.next());
        TreeSet<String> ans = new TreeSet<>();
        while (m-- > 0) {
            String s = in.next();
            if (a.contains(s)) ans.add(s);
        }
        println(ans.size());
        for (String s : ans) println(s);
    }
}
