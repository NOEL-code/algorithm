// 원본: python/백준/자료구조/덱, 큐/2346 풍선 터뜨리기.py

package 백준.자료구조.덱_큐;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.StringTokenizer;

public class Boj_2346 {
    static final Input in = new Input();
    static final StringBuilder out = new StringBuilder();

    public static void main(String[] args) throws Exception {
        solve();
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));
        writer.write(out.toString());
        writer.flush();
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
        ArrayDeque<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            q.add(i);
        }
        while (!q.isEmpty()) {
            int idx = q.removeFirst();
            out.append(idx + 1).append(' ');
            if (q.isEmpty()) {
                break;
            }
            int move = a[idx];
            if (move > 0) {
                for (int j = 0; j < (move - 1) % q.size(); j++) {
                    q.addLast(q.removeFirst());
                }
            } else {
                for (int j = 0; j < (-move) % q.size(); j++) {
                    q.addFirst(q.removeLast());
                }
            }
        }
    }
}
