// 원본: python/백준/부르트 포스/1065 한수.py

package 백준.부르트_포스;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Boj_1065 {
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

    static void solve() throws Exception {
        int n = in.nextInt(), ans = 0;
        for (int i = 1; i <= n; i++) {
            String s = Integer.toString(i);
            boolean ok = true;
            for (int j = 2; j < s.length(); j++) {
                if (s.charAt(j) - s.charAt(j - 1) != s.charAt(1) - s.charAt(0)) {
                    ok = false;
                }
            }
            if (ok) {
                ans++;
            }
        }
        println(ans);
    }
}
