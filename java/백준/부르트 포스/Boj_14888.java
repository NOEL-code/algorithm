// 원본: python/백준/부르트 포스/14888 연산자 끼워넣기.py

package 백준.부르트_포스;

import java.io.*;
import java.util.*;

public class Boj_14888 {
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
        int n = in.nextInt();
        numbers = ints(n);
        operators = ints(4);
        calculate(1, numbers[0]);
        println(maximum);
        println(minimum);
    }

    static int[] numbers, operators;
    static long maximum = Long.MIN_VALUE, minimum = Long.MAX_VALUE;

    static void calculate(int i, long value) {
        if (i == numbers.length) {
            maximum = Math.max(maximum, value);
            minimum = Math.min(minimum, value);
            return;
        }
        for (int op = 0; op < 4; op++)
            if (operators[op] > 0) {
                operators[op]--;
                long next =
                        op == 0
                                ? value + numbers[i]
                                : op == 1
                                        ? value - numbers[i]
                                        : op == 2 ? value * numbers[i] : value / numbers[i];
                calculate(i + 1, next);
                operators[op]++;
            }
    }
}
