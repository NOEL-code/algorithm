// 원본: python/백준/다이나믹 프로그래밍/30805 사전 순 최대 공통 부분 수열.py

package 백준.다이나믹_프로그래밍;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Boj_30805 {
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
        int n = in.nextInt();
        int[] a = ints(n);
        int m = in.nextInt();
        int[] b = ints(m);
        List<Integer> ans = new ArrayList<>();
        int l = 0, r = 0;
        while (l < n && r < m) {
            int best = -1, ai = -1, bi = -1;
            for (int i = l; i < n; i++) {
                if (a[i] > best) {
                    for (int j = r; j < m; j++) {
                        if (a[i] == b[j]) {
                            best = a[i];
                            ai = i;
                            bi = j;
                            break;
                        }
                    }
                }
            }
            if (ai < 0) {
                break;
            }
            ans.add(best);
            l = ai + 1;
            r = bi + 1;
        }
        println(ans.size());
        for (int v : ans) {
            out.append(v).append(' ');
        }
    }
}
