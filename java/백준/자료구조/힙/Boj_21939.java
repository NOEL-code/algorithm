// 원본: python/백준/자료구조/힙/21939 문제 추천 시스템.py

package 백준.자료구조.힙;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.TreeSet;

public class Boj_21939 {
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
        TreeSet<int[]> set =
            new TreeSet<>(Comparator.<int[]>comparingInt(x -> x[1]).thenComparingInt(x -> x[0]));
        Map<Integer, int[]> map = new HashMap<>();
        while (n-- > 0) {
            int[] p = ints(2);
            set.add(p);
            map.put(p[0], p);
        }
        int m = in.nextInt();
        while (m-- > 0) {
            String cmd = in.next();
            int p = in.nextInt();
            if (cmd.equals("recommend")) {
                println((p == 1 ? set.last() : set.first())[0]);
            } else if (cmd.equals("solved")) {
                int[] old = map.remove(p);
                if (old != null) {
                    set.remove(old);
                }
            } else {
                int level = in.nextInt();
                int[] old = map.remove(p);
                if (old != null) {
                    set.remove(old);
                }
                int[] value = {p, level};
                map.put(p, value);
                set.add(value);
            }
        }
    }
}
