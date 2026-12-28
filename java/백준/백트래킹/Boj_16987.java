// 원본: python/백준/백트래킹/16987 계란으로 계란치기.py

package 백준.백트래킹;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Boj_16987 {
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
        for (int i = 0; i < n; i++) {
            a[i] = in.nextInt();
        }
        return a;
    }

    static int[][] matrix(int n, int m) throws IOException {
        int[][] a = new int[n][];
        for (int i = 0; i < n; i++) {
            a[i] = ints(m);
        }
        return a;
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
        eggs = matrix(n, 2);
        hit(0);
        println(best);
    }

    static int[][] eggs;
    static int best;

    static void hit(int i) {
        if (i == eggs.length) {
            int count = 0;
            for (int[] egg : eggs) {
                if (egg[0] <= 0) {
                    count++;
                }
            }
            best = Math.max(best, count);
            return;
        }
        if (eggs[i][0] <= 0) {
            hit(i + 1);
            return;
        }
        boolean any = false;
        for (int j = 0; j < eggs.length; j++) {
            if (j != i && eggs[j][0] > 0) {
                any = true;
                eggs[i][0] -= eggs[j][1];
                eggs[j][0] -= eggs[i][1];
                hit(i + 1);
                eggs[i][0] += eggs[j][1];
                eggs[j][0] += eggs[i][1];
            }
        }
        if (!any) {
            hit(i + 1);
        }
    }
}
