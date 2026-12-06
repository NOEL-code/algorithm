// 원본: python/library/coding_test/binary_search.py

package library.coding_test;

import java.io.*;
import java.util.*;

class CodingTest_binary_search {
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

    static int lowerBound(int[] a, int value) {
        int l = 0, r = a.length;
        while (l < r) {
            int m = (l + r) >>> 1;
            if (a[m] < value) l = m + 1;
            else r = m;
        }
        return l;
    }

    static void solve() throws Exception {
        int[] a = {1, 2, 2, 2, 5, 8};
        println(binarySearchFor(a, 5, 0, a.length - 1));
        println(lowerBound(a, 2));
        println(lowerBound(a, 2) + " " + upperBound(a, 2));
        println(upperBound(a, 2) - lowerBound(a, 2));
        println(firstTrue(0, 100, x -> x * x >= 30));
        println(maxCableLength(new int[] {802, 743, 457, 539}, 11));
    }

    // 오름차순 배열. 일치하는 인덱스가 없으면 -1.
    static int binarySearchRecursive(int[] a, int target, int l, int r) {
        if (l > r) return -1;
        int m = (l + r) >>> 1;
        if (a[m] == target) return m;
        return a[m] > target
                ? binarySearchRecursive(a, target, l, m - 1)
                : binarySearchRecursive(a, target, m + 1, r);
    }

    static int binarySearchFor(int[] a, int target, int l, int r) {
        while (l <= r) {
            int m = (l + r) >>> 1;
            if (a[m] == target) return m;
            if (a[m] < target) l = m + 1;
            else r = m - 1;
        }
        return -1;
    }

    static int upperBound(int[] a, int target) {
        int l = 0, r = a.length;
        while (l < r) {
            int m = (l + r) >>> 1;
            if (a[m] <= target) l = m + 1;
            else r = m;
        }
        return l;
    }

    static long firstTrue(long l, long r, java.util.function.LongPredicate check) {
        long ans = r + 1;
        while (l <= r) {
            long m = l + (r - l) / 2;
            if (check.test(m)) {
                ans = m;
                r = m - 1;
            } else l = m + 1;
        }
        return ans;
    }

    static long maxCableLength(int[] cables, int required) {
        long l = 1, r = 0, ans = 0;
        for (int x : cables) r = Math.max(r, x);
        while (l <= r) {
            long m = (l + r) / 2, count = 0;
            for (int x : cables) count += x / m;
            if (count >= required) {
                ans = m;
                l = m + 1;
            } else r = m - 1;
        }
        return ans;
    }
}
