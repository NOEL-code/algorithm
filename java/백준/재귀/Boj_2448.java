// 원본: python/백준/재귀/2448 별 찍기 - 11.py

package 백준.재귀;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Boj_2448 {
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
        char[][] a = new char[n][2 * n - 1];
        for (char[] row : a) {
            Arrays.fill(row, ' ');
        }
        star(a, 0, n - 1, n);
        for (char[] row : a) {
            println(new String(row));
        }
    }

    static void star(char[][] a, int r, int c, int n) {
        if (n == 3) {
            a[r][c] = '*';
            a[r + 1][c - 1] = a[r + 1][c + 1] = '*';
            for (int j = -2; j <= 2; j++) {
                a[r + 2][c + j] = '*';
            }
            return;
        }
        int h = n / 2;
        star(a, r, c, h);
        star(a, r + h, c - h, h);
        star(a, r + h, c + h, h);
    }
}
