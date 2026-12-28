// 원본: python/백준/정렬/1461 도서관.py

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

public class Boj_1461 {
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
        int n = in.nextInt(), m = in.nextInt(), max = 0, ans = 0;
        List<Integer> left = new ArrayList<>(), right = new ArrayList<>();
        for (int v : ints(n)) {
            max = Math.max(max, Math.abs(v));
            if (v < 0) {
                left.add(-v);
            } else {
                right.add(v);
            }
        }
        left.sort(Comparator.reverseOrder());
        right.sort(Comparator.reverseOrder());
        for (int i = 0; i < left.size(); i += m) {
            ans += 2 * left.get(i);
        }
        for (int i = 0; i < right.size(); i += m) {
            ans += 2 * right.get(i);
        }
        println(ans - max);
    }
}
