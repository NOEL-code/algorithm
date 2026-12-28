// 원본: python/백준/투포인터/trie.py

package 백준.투포인터;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class TrieExample {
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
        Trie trie = new Trie();
        trie.insert("apple");
        println(trie.contains("apple"));
        println(trie.contains("app"));
        println(trie.startsWith("app"));
    }

    static class Trie {
        Map<Character, Trie> children = new HashMap<>();
        boolean terminal;

        void insert(String s) {
            Trie node = this;
            for (char c : s.toCharArray()) {
                node = node.children.computeIfAbsent(c, k -> new Trie());
            }
            node.terminal = true;
        }

        Trie search(String s) {
            Trie node = this;
            for (char c : s.toCharArray()) {
                node = node.children.get(c);
                if (node == null) {
                    return null;
                }
            }
            return node;
        }

        boolean contains(String s) {
            Trie node = search(s);
            return node != null && node.terminal;
        }

        boolean startsWith(String s) {
            return search(s) != null;
        }
    }
}
