// 원본: python/library/coding_test/dp.py

package library.coding_test;

import java.io.*;
import java.util.*;

class CodingTest_dp {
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
        println(minCoins(new int[] {1, 3, 4}, 6));
        println(knapsack(new int[][] {{6, 13}, {4, 8}, {3, 6}, {5, 12}}, 7));
        println(lisLength(new int[] {10, 20, 10, 30, 20, 50}));
    }

    // 양수 동전을 무제한 사용. 불가능하면 -1.
    static int minCoins(int[] coins, int target) {
        int[] d = new int[target + 1];
        Arrays.fill(d, target + 1);
        d[0] = 0;
        for (int i = 1; i <= target; i++)
            for (int coin : coins) if (coin <= i) d[i] = Math.min(d[i], d[i - coin] + 1);
        return d[target] > target ? -1 : d[target];
    }

    // 각 물건을 한 번만 사용. items 원소는 {무게, 가치}.
    static long knapsack(int[][] items, int capacity) {
        long[] d = new long[capacity + 1];
        for (int[] item : items)
            for (int j = capacity; j >= item[0]; j--)
                d[j] = Math.max(d[j], d[j - item[0]] + item[1]);
        return d[capacity];
    }

    static int lisLength(int[] a) {
        int[] tails = new int[a.length];
        int len = 0;
        for (int x : a) {
            int l = 0, r = len;
            while (l < r) {
                int m = (l + r) / 2;
                if (tails[m] < x) l = m + 1;
                else r = m;
            }
            tails[l] = x;
            if (l == len) len++;
        }
        return len;
    }
}
