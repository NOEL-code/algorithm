// 원본: python/백준/백트래킹/15686 치킨 배달.py

package 백준.백트래킹;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Boj_15686 {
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
        choose = in.nextInt();
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                int v = in.nextInt();
                if (v == 1) {
                    houses.add(new int[] {r, c});
                }
                if (v == 2) {
                    stores.add(new int[] {r, c});
                }
            }
        }
        selected = new int[choose];
        select(0, 0);
        println(best);
    }

    static List<int[]> houses = new ArrayList<>(), stores = new ArrayList<>();
    static int choose, best = Integer.MAX_VALUE;
    static int[] selected;

    static void select(int depth, int start) {
        if (depth == choose) {
            int sum = 0;
            for (int[] h : houses) {
                int d = Integer.MAX_VALUE;
                for (int i : selected) {
                    int[] s = stores.get(i);
                    d = Math.min(d, Math.abs(h[0] - s[0]) + Math.abs(h[1] - s[1]));
                }
                sum += d;
            }
            best = Math.min(best, sum);
            return;
        }
        for (int i = start; i <= stores.size() - (choose - depth); i++) {
            selected[depth] = i;
            select(depth + 1, i + 1);
        }
    }
}
