// 원본: python/library/coding_test/array_patterns.py

package library.coding_test;

import java.io.*;
import java.util.*;

class CodingTest_array_patterns {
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
        long[] p = prefixSum(new int[] {3, 1, 4, 1, 5});
        println(p[4] - p[1]);
        println(Arrays.toString(findPair(new int[] {1, 2, 4, 7, 11}, 9)));
        println(minSubarrayLength(new int[] {2, 3, 1, 2, 4, 3}, 7));
        println(maxWindowSum(new int[] {-5, -2, -3, -1}, 2));
    }

    static long[] prefixSum(int[] values) {
        long[] p = new long[values.length + 1];
        for (int i = 0; i < values.length; i++) p[i + 1] = p[i] + values[i];
        return p;
    }

    // 오름차순 배열에서 합이 target인 두 인덱스. 없으면 null.
    static int[] findPair(int[] a, long target) {
        int l = 0, r = a.length - 1;
        while (l < r) {
            long s = (long) a[l] + a[r];
            if (s == target) return new int[] {l, r};
            if (s < target) l++;
            else r--;
        }
        return null;
    }

    // 양수 배열 및 양수 target 전용. 없으면 0.
    static int minSubarrayLength(int[] a, long target) {
        int l = 0, ans = a.length + 1;
        long sum = 0;
        for (int r = 0; r < a.length; r++) {
            sum += a[r];
            while (sum >= target) {
                ans = Math.min(ans, r - l + 1);
                sum -= a[l++];
            }
        }
        return ans > a.length ? 0 : ans;
    }

    static long maxWindowSum(int[] a, int k) {
        if (k < 1 || k > a.length) throw new IllegalArgumentException("잘못된 윈도우 크기");
        long sum = 0;
        for (int i = 0; i < k; i++) sum += a[i];
        long ans = sum;
        for (int i = k; i < a.length; i++) {
            sum += (long) a[i] - a[i - k];
            ans = Math.max(ans, sum);
        }
        return ans;
    }
}
