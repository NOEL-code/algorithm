// 원본: python/백준/자료구조/덱, 큐/대관람차.py

package 백준.자료구조.덱_큐;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.StringTokenizer;

class FerrisWheel {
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

        long nextLong() throws IOException {
            return Long.parseLong(next());
        }

        String line() throws IOException {
            tokens = null;
            return reader.readLine();
        }
    }

    static void solve() throws Exception {
        int roomSize = 4;
        int[] people = {2, 3, 1, 5};
        ArrayDeque<Integer> q = new ArrayDeque<>();
        q.add(people[0]);
        for (int i = 1; i < roomSize; i++) {
            q.add(0);
        }
        int next = 1, time = 0;
        while (!q.isEmpty()) {
            time++;
            int size = q.size();
            for (int i = 0; i < size; i++) {
                q.addLast(q.removeFirst() - 1);
            }
            if (q.peekFirst() <= 0) {
                q.removeFirst();
            }
            if (next < people.length && q.size() < roomSize) {
                q.addLast(people[next++]);
            }
            if (!q.isEmpty()) {
                q.addLast(q.removeFirst());
            }
        }
        println(time);
    }
}
