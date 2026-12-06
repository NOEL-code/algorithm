// 원본: python/백준/그리디/1744 수 묶기.py

package 백준.그리디;

import java.io.*;
import java.util.*;

public class Boj_1744 {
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
        int n = in.nextInt();
        List<Integer> pos = new ArrayList<>(), neg = new ArrayList<>();
        long ans = 0;
        while (n-- > 0) {
            int x = in.nextInt();
            if (x > 1) pos.add(x);
            else if (x <= 0) neg.add(x);
            else ans++;
        }
        pos.sort(Comparator.reverseOrder());
        Collections.sort(neg);
        for (List<Integer> a : Arrays.asList(pos, neg))
            for (int i = 0; i < a.size(); i += 2)
                ans += i + 1 < a.size() ? (long) a.get(i) * a.get(i + 1) : a.get(i);
        println(ans);
    }
}
