// 원본: python/백준/다이나믹 프로그래밍/9184 신나는 함수 실행.py

package 백준.다이나믹_프로그래밍;

import java.io.*;
import java.util.*;

public class Boj_9184 {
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
        int[][][] w = new int[21][21][21];
        for (int a = 0; a <= 20; a++)
            for (int b = 0; b <= 20; b++)
                for (int c = 0; c <= 20; c++) {
                    if (a == 0 || b == 0 || c == 0) w[a][b][c] = 1;
                    else if (a < b && b < c)
                        w[a][b][c] = w[a][b][c - 1] + w[a][b - 1][c - 1] - w[a][b - 1][c];
                    else
                        w[a][b][c] =
                                w[a - 1][b][c]
                                        + w[a - 1][b - 1][c]
                                        + w[a - 1][b][c - 1]
                                        - w[a - 1][b - 1][c - 1];
                }
        while (true) {
            int a = in.nextInt(), b = in.nextInt(), c = in.nextInt();
            if (a == -1 && b == -1 && c == -1) break;
            int ans =
                    a <= 0 || b <= 0 || c <= 0
                            ? 1
                            : a > 20 || b > 20 || c > 20 ? w[20][20][20] : w[a][b][c];
            println("w(" + a + ", " + b + ", " + c + ") = " + ans);
        }
    }
}
