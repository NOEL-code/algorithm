// 원본: python/백준/자료구조/스택, 집합/12789 도키도키 간식드리미.py

package 백준.자료구조.스택_집합;

import java.io.*;
import java.util.*;

public class Boj_12789 {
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
        int n = in.nextInt(), next = 1;
        ArrayDeque<Integer> s = new ArrayDeque<>();
        for (int x : ints(n)) {
            if (x == next) next++;
            else s.push(x);
            while (!s.isEmpty() && s.peek() == next) {
                s.pop();
                next++;
            }
        }
        println(next == n + 1 ? "Nice" : "Sad");
    }
}
