// 원본: python/백준/자료구조/덱, 큐/13335 트럭.py

package 백준.자료구조.덱_큐;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.StringTokenizer;

public class Boj_13335 {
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
        int n = in.nextInt(), w = in.nextInt(), limit = in.nextInt();
        int[] a = ints(n);
        ArrayDeque<Integer> bridge = new ArrayDeque<>();
        for (int i = 0; i < w; i++) {
            bridge.add(0);
        }
        int i = 0, load = 0, time = 0;
        while (i < n || load > 0) {
            time++;
            load -= bridge.remove();
            if (i < n && load + a[i] <= limit) {
                load += a[i];
                bridge.add(a[i++]);
            } else {
                bridge.add(0);
            }
        }
        println(time);
    }
}
