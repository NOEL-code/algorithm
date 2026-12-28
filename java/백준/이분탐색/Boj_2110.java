// 원본: python/백준/이분탐색/2110 공유기 설치.py

package 백준.이분탐색;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Boj_2110 {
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

    static int[] ints(int n) throws IOException {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = in.nextInt();
        }
        return a;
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
        int n = in.nextInt(), c = in.nextInt();
        int[] a = ints(n);
        Arrays.sort(a);
        int l = 1, r = a[n - 1] - a[0], ans = 0;
        while (l <= r) {
            int mid = l + (r - l) / 2, count = 1, last = a[0];
            for (int x : a) {
                if (x - last >= mid) {
                    count++;
                    last = x;
                }
            }
            if (count >= c) {{
                ans = mid;
                l = mid + 1;
            }
                ans = mid;
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }
        println(ans);
    }
}
