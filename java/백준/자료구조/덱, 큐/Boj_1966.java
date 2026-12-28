// 원본: python/백준/자료구조/덱, 큐/1966 프린터 큐.py

package 백준.자료구조.덱_큐;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.StringTokenizer;

public class Boj_1966 {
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
        int t = in.nextInt();
        while (t-- > 0) {
            int n = in.nextInt(), target = in.nextInt(), count = 0;
            ArrayDeque<int[]> q = new ArrayDeque<>();
            int[] freq = new int[10];
            for (int i = 0; i < n; i++) {
                int p = in.nextInt();
                q.add(new int[] {i, p});
                freq[p]++;
            }
            while (!q.isEmpty()) {
                int[] x = q.remove();
                boolean higher = false;
                for (int p = x[1] + 1; p <= 9; p++) {
                    if (freq[p] > 0) {
                        higher = true;
                    }
                }
                if (higher) {
                    q.add(x);
                } else {
                    freq[x[1]]--;
                    count++;
                    if (x[0] == target) {
                        println(count);
                        break;
                    }
                }
            }
        }
    }
}
