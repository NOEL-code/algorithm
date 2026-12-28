// 원본: python/백준/부르트 포스/겹쳐지지 않는 두 직사각형.py

package 백준.부르트_포스;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class NonOverlappingRectangles {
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
        long[][] p = new long[n + 1][m + 1];
        for (int r = 1; r <= n; r++) {
            for (int c = 1; c <= m; c++) {
                p[r][c] = in.nextInt() + p[r - 1][c] + p[r][c - 1] - p[r - 1][c - 1];
            }
        }
        List<long[]> rects = new ArrayList<>();
        for (int a = 0; a < n; a++) {
            for (int b = 0; b < m; b++) {
                for (int c = a + 1; c <= n; c++) {
                    for (int d = b + 1; d <= m; d++) {
                        rects.add(new long[] {a, b, c, d, p[c][d] - p[a][d] - p[c][b] + p[a][b]});
                    }
                }
            }
        }
        long ans = Long.MIN_VALUE;
        for (int i = 0; i < rects.size(); i++) {
            for (int j = i + 1; j < rects.size(); j++) {
                long[] a = rects.get(i), b = rects.get(j);
                if (a[2] <= b[0] || b[2] <= a[0] || a[3] <= b[1] || b[3] <= a[1]) {
                    ans = Math.max(ans, a[4] + b[4]);
                }
            }
        }
        println(ans);
    }
}
