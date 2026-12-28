// 원본: python/백준/자료구조/스택, 집합/9935 문자열 폭발.py

package 백준.자료구조.스택_집합;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Boj_9935 {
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
    }

    static void solve() throws Exception {
        String s = in.next(), bomb = in.next();
        char[] stack = new char[s.length()];
        int len = 0;
        for (char c : s.toCharArray()) {
            stack[len++] = c;
            if (len >= bomb.length()) {
                boolean match = true;
                for (int j = 0; j < bomb.length(); j++) {
                    if (stack[len - bomb.length() + j] != bomb.charAt(j)) {
                        match = false;
                        break;
                    }
                }
                if (match) {
                    len -= bomb.length();
                }
            }
        }
        println(len == 0 ? "FRULA" : new String(stack, 0, len));
    }
}
