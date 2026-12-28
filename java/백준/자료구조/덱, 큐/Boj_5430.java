// 원본: python/백준/자료구조/덱, 큐/5430 AC.py

package 백준.자료구조.덱_큐;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Boj_5430 {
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
            String commands = in.next();
            int n = in.nextInt();
            String raw = in.next();
            String[] a = raw.substring(1, raw.length() - 1).split(",");
            int l = 0, r = n - 1;
            boolean reverse = false, error = false;
            for (char c : commands.toCharArray()) {
                if (c == 'R') {
                    reverse = !reverse;
                } else if (l > r) {
                    error = true;
                    break;
                } else if (reverse) {
                    r--;
                } else {
                    l++;
                }
            }
            if (error) {
                println("error");
                continue;
            }
            out.append('[');
            for (int i = 0; i <= r - l; i++) {
                if (i > 0) {
                    out.append(',');
                }
                out.append(a[reverse ? r - i : l + i]);
            }
            out.append("]\n");
        }
    }
}
