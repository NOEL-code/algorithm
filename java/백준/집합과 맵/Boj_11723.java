// 원본: python/백준/집합과 맵/11723 집합.py

package 백준.집합과_맵;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Boj_11723 {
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
        int m = in.nextInt(), mask = 0;
        while (m-- > 0) {
            String cmd = in.next();
            if (cmd.equals("all")) {
                mask = (1 << 21) - 2;
            } else if (cmd.equals("empty")) {
                mask = 0;
            } else {
                int bit = 1 << in.nextInt();
                switch (cmd) {
                    case "add":
                        mask |= bit;
                        break;
                    case "remove":
                        mask &= ~bit;
                        break;
                    case "toggle":
                        mask ^= bit;
                        break;
                    case "check":
                        println((mask & bit) != 0 ? 1 : 0);
                }
            }
        }
    }
}
