// 원본: python/백준/정렬/17140 이차원 배열과 연산.py

package 백준.정렬;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.StringTokenizer;

public class Boj_17140 {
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
        int r = in.nextInt() - 1, c = in.nextInt() - 1, k = in.nextInt(), rows = 3, cols = 3;
        int[][] a = new int[100][100];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                a[i][j] = in.nextInt();
            }
        }
        for (int t = 0; t <= 100; t++) {
            if (a[r][c] == k) {
                println(t);
                return;
            }
            if (t == 100) {
                break;
            }
            boolean byRow = rows >= cols;
            int count = byRow ? rows : cols, len = byRow ? cols : rows, next = 0;
            int[][] b = new int[100][100];
            for (int i = 0; i < count; i++) {
                int[] f = new int[101];
                for (int j = 0; j < len; j++) {
                    int v = byRow ? a[i][j] : a[j][i];
                    if (v != 0) {
                        f[v]++;
                    }
                }
                List<int[]> pairs = new ArrayList<>();
                for (int v = 1; v <= 100; v++) {
                    if (f[v] > 0) {
                        pairs.add(new int[] {v, f[v]});
                    }
                }
                pairs.sort(Comparator.<int[]>comparingInt(x -> x[1]).thenComparingInt(x -> x[0]));
                int pos = 0;
                for (int[] p : pairs) {
                    if (pos == 100) {
                        break;
                    }
                    if (byRow) {
                        b[i][pos++] = p[0];
                        b[i][pos++] = p[1];
                    } else {
                        b[pos++][i] = p[0];
                        b[pos++][i] = p[1];
                    }
                }
                next = Math.max(next, pos);
            }
            a = b;
            if (byRow) {
                cols = next;
            } else {
                rows = next;
            }
        }
        println(-1);
    }
}
