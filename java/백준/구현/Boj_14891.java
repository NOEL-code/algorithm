// 원본: python/백준/구현/14891 톱니바퀴.py

package 백준.구현;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Boj_14891 {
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
        int[][] w = new int[4][8];
        for (int i = 0; i < 4; i++) {
            String s = in.next();
            for (int j = 0; j < 8; j++) {
                w[i][j] = s.charAt(j) - '0';
            }
        }
        int k = in.nextInt();
        while (k-- > 0) {
            int idx = in.nextInt() - 1, dir = in.nextInt();
            int[] rot = new int[4];
            rot[idx] = dir;
            for (int i = idx - 1; i >= 0 && w[i][2] != w[i + 1][6]; i--) {
                rot[i] = -rot[i + 1];
            }
            for (int i = idx + 1; i < 4 && w[i - 1][2] != w[i][6]; i++) {
                rot[i] = -rot[i - 1];
            }
            for (int i = 0; i < 4; i++) {
                if (rot[i] != 0) {
                    int[] next = new int[8];
                    for (int j = 0; j < 8; j++) {
                        next[(j + rot[i] + 8) % 8] = w[i][j];
                    }
                    w[i] = next;
                }
            }
        }
        int ans = 0;
        for (int i = 0; i < 4; i++) {
            ans += w[i][0] << i;
        }
        println(ans);
    }
}
