// 원본: python/백준/구현/20055 컨베이어 벨트 위의 로봇.py

package 백준.구현;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Boj_20055 {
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
        int n = in.nextInt(), k = in.nextInt();
        int[] belt = ints(2 * n);
        boolean[] robots = new boolean[n];
        int step = 0;
        while (true) {
            step++;
            int last = belt[2 * n - 1];
            System.arraycopy(belt, 0, belt, 1, 2 * n - 1);
            belt[0] = last;
            for (int i = n - 1; i > 0; i--) {
                robots[i] = robots[i - 1];
            }
            robots[0] = false;
            robots[n - 1] = false;
            for (int i = n - 2; i >= 0; i--) {
                if (robots[i] && !robots[i + 1] && belt[i + 1] > 0) {
                    robots[i] = false;
                    robots[i + 1] = true;
                    belt[i + 1]--;
                }
            }
            robots[n - 1] = false;
            if (belt[0] > 0) {
                robots[0] = true;
                belt[0]--;
            }
            int zero = 0;
            for (int v : belt) {
                if (v == 0) {
                    zero++;
                }
            }
            if (zero >= k) {
                break;
            }
        }
        println(step);
    }
}
