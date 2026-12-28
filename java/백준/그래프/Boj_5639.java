// 원본: python/백준/그래프/5639 이진 검색 트리.py

package 백준.그래프;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Boj_5639 {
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
    }

    static void solve() throws Exception {
        List<Integer> a = new ArrayList<>();
        String token;
        while ((token = in.next()) != null) {
            a.add(Integer.parseInt(token));
        }
        ArrayDeque<int[]> stack = new ArrayDeque<>();
        stack.push(new int[] {0, a.size(), 0});
        while (!stack.isEmpty()) {
            int[] f = stack.pop();
            int l = f[0], r = f[1];
            if (l >= r) {
                continue;
            }
            if (f[2] == 1) {
                println(a.get(l));
                continue;
            }
            int mid = l + 1;
            while (mid < r && a.get(mid) < a.get(l)) {
                mid++;
            }
            stack.push(new int[] {l, r, 1});
            stack.push(new int[] {mid, r, 0});
            stack.push(new int[] {l + 1, mid, 0});
        }
    }
}
