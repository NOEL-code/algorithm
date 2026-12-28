// 원본: python/백준/백트래킹/9663 N-Queen.py

package 백준.백트래킹;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Boj_9663 {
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
        int n = in.nextInt();
        println(queens(n, 0, 0, 0, 0));
    }

    static long queens(int n, int row, int cols, int left, int right) {
        if (row == n) {
            return 1;
        }
        int available = ((1 << n) - 1) & ~(cols | left | right);
        long ans = 0;
        while (available != 0) {
            int bit = available & -available;
            available -= bit;
            ans += queens(n, row + 1, cols | bit, (left | bit) << 1, (right | bit) >>> 1);
        }
        return ans;
    }
}
