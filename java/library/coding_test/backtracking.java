// 원본: python/library/coding_test/backtracking.py

package library.coding_test;

import java.io.*;
import java.util.*;

class CodingTest_backtracking {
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
        println(permutations(3, 2));
        println(combinations(3, 2));
    }

    static List<List<Integer>> permutations(int n, int length) {
        List<List<Integer>> result = new ArrayList<>();
        permutationDfs(n, length, new ArrayList<>(), new boolean[n + 1], result);
        return result;
    }

    static void permutationDfs(
            int n, int length, List<Integer> path, boolean[] used, List<List<Integer>> result) {
        if (path.size() == length) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = 1; i <= n; i++)
            if (!used[i]) {
                used[i] = true;
                path.add(i);
                permutationDfs(n, length, path, used, result);
                path.remove(path.size() - 1);
                used[i] = false;
            }
    }

    static List<List<Integer>> combinations(int n, int length) {
        List<List<Integer>> result = new ArrayList<>();
        combinationDfs(n, length, 1, new ArrayList<>(), result);
        return result;
    }

    static void combinationDfs(
            int n, int length, int start, List<Integer> path, List<List<Integer>> result) {
        if (path.size() == length) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = start; i <= n - (length - path.size()) + 1; i++) {
            path.add(i);
            combinationDfs(n, length, i + 1, path, result);
            path.remove(path.size() - 1);
        }
    }
}
