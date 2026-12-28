// 원본: python/백준/그래프/프로이드-워셜/1389 케빈 베이컨의 6단계 법칙.py

package 백준.그래프.프로이드_워셜;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Boj_1389 {
    static final Input in = new Input();
    static final StringBuilder out = new StringBuilder();
    static final long INF = Long.MAX_VALUE / 4;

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
        long[][] d = new long[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(d[i], INF);
            d[i][i] = 0;
        }
        int m = in.nextInt();
        while (m-- > 0) {
            int a = in.nextInt() - 1, b = in.nextInt() - 1;
            long w = 1;
            d[a][b] = Math.min(d[a][b], w);
            d[b][a] = w;
        }
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (d[i][k] != INF && d[k][j] != INF) {
                        d[i][j] = Math.min(d[i][j], d[i][k] + d[k][j]);
                    }
                }
            }
        }
        int ans = 0;
        long best = Long.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            long sum = 0;
            for (long v : d[i]) {
                sum += v;
            }
            if (sum < best) {
                best = sum;
                ans = i + 1;
            }
        }
        println(ans);
    }
}
