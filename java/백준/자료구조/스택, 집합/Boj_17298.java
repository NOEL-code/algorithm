// 원본: python/백준/자료구조/스택, 집합/17298 오큰수.py

package 백준.자료구조.스택_집합;

import java.io.*;
import java.util.*;

public class Boj_17298 {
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
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        return a;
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
        int n = in.nextInt();
        int[] a = ints(n), ans = new int[n], stack = new int[n];
        Arrays.fill(ans, -1);
        int top = 0;
        for (int i = 0; i < n; i++) {
            while (top > 0 && a[stack[top - 1]] < a[i]) ans[stack[--top]] = a[i];
            stack[top++] = i;
        }
        for (int x : ans) out.append(x).append(' ');
    }
}
