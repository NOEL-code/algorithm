// 원본: python/백준/구현/20056 마법사 상어와 파이어볼.py

package 백준.구현;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

public class Boj_20056 {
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
        int n = in.nextInt(), m = in.nextInt(), k = in.nextInt();
        List<int[]> balls = new ArrayList<>();
        while (m-- > 0) {
            int[] b = ints(5);
            b[0]--;
            b[1]--;
            balls.add(b);
        }
        int[] dr = {-1, -1, 0, 1, 1, 1, 0, -1}, dc = {0, 1, 1, 1, 0, -1, -1, -1};
        while (k-- > 0) {
            Map<Integer, List<int[]>> cells = new HashMap<>();
            for (int[] b : balls) {
                b[0] = Math.floorMod(b[0] + dr[b[4]] * (b[3] % n), n);
                b[1] = Math.floorMod(b[1] + dc[b[4]] * (b[3] % n), n);
                cells.computeIfAbsent(b[0] * n + b[1], x -> new ArrayList<>()).add(b);
            }
            balls = new ArrayList<>();
            for (List<int[]> group : cells.values()) {
                if (group.size() == 1) {
                    balls.add(group.get(0));
                    continue;
                }
                int mass = 0, speed = 0, parity = group.get(0)[4] % 2;
                boolean same = true;
                for (int[] b : group) {
                    mass += b[2];
                    speed += b[3];
                    if (b[4] % 2 != parity) {
                        same = false;
                    }
                }
                mass /= 5;
                speed /= group.size();
                if (mass == 0) {
                    continue;
                }
                int[] first = group.get(0);
                for (int dir = same ? 0 : 1; dir < 8; dir += 2) {
                    balls.add(new int[] {first[0], first[1], mass, speed, dir});
                }
            }
        }
        long ans = 0;
        for (int[] b : balls) {
            ans += b[2];
        }
        println(ans);
    }
}
