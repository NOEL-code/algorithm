// 원본: python/백준/다이나믹 프로그래밍/2193 이친수.py

package 백준.다이나믹_프로그래밍;

import java.io.*;
import java.math.BigInteger;
import java.util.*;

public class Boj_2193 {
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
        BigInteger a = BigInteger.ZERO, b = BigInteger.ONE;
        for (int i = 1; i < n; i++) {
            BigInteger c = a.add(b);
            a = b;
            b = c;
        }
        println(b);
    }
}
