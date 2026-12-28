// 원본: python/백준/백트래킹/1759 암호 만들기.py

package 백준.백트래킹;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Boj_1759 {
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
        length = in.nextInt();
        int c = in.nextInt();
        letters = new char[c];
        for (int i = 0; i < c; i++) {
            letters[i] = in.next().charAt(0);
        }
        Arrays.sort(letters);
        password(0, 0, 0, new StringBuilder());
    }

    static int length;
    static char[] letters;

    static void password(int start, int vowels, int consonants, StringBuilder path) {
        if (path.length() == length) {
            if (vowels >= 1 && consonants >= 2) {
                println(path);
            }
            return;
        }
        for (int i = start; i < letters.length; i++) {
            char ch = letters[i];
            boolean vowel = "aeiou".indexOf(ch) >= 0;
            path.append(ch);
            password(i + 1, vowels + (vowel ? 1 : 0), consonants + (vowel ? 0 : 1), path);
            path.setLength(path.length() - 1);
        }
    }
}
