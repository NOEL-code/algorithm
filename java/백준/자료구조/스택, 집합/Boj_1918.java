// 원본: python/백준/자료구조/스택, 집합/1918 후위 표기식.py

package 백준.자료구조.스택_집합;

import java.io.*;
import java.util.*;

public class Boj_1918 {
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
                if (line == null) return null;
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
        String s = in.next();
        ArrayDeque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (Character.isLetter(c)) out.append(c);
            else if (c == '(') stack.push(c);
            else if (c == ')') {
                while (stack.peek() != '(') out.append(stack.pop());
                stack.pop();
            } else {
                while (!stack.isEmpty()
                        && stack.peek() != '('
                        && precedence(stack.peek()) >= precedence(c)) out.append(stack.pop());
                stack.push(c);
            }
        }
        while (!stack.isEmpty()) out.append(stack.pop());
        out.append('\n');
    }

    static int precedence(char c) {
        return c == '+' || c == '-' ? 1 : 2;
    }
}
