// 원본: python/백준/집합과 맵/1620 나는야 포켓몬 마스터 이다솜.py

package 백준.집합과_맵;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class Boj_1620 {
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
        int n = in.nextInt(), m = in.nextInt();
        String[] names = new String[n + 1];
        Map<String, Integer> ids = new HashMap<>();
        for (int i = 1; i <= n; i++) {
            names[i] = in.next();
            ids.put(names[i], i);
        }
        while (m-- > 0) {
            String s = in.next();
            println(Character.isDigit(s.charAt(0)) ? names[Integer.parseInt(s)] : ids.get(s));
        }
    }
}
