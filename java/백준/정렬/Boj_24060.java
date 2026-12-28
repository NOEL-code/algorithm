// 원본: python/백준/정렬/24060 알고리즘 수업 - 병합 정렬1.py

package 백준.정렬;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Boj_24060 {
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
        int n = in.nextInt();
        target = in.nextInt();
        int[] a = ints(n);
        mergeSort(a, new int[n], 0, n - 1);
        println(answer);
    }

    static int target, count, answer = -1;

    static void mergeSort(int[] a, int[] tmp, int l, int r) {
        if (l >= r) {
            return;
        }
        int m = (l + r) / 2;
        mergeSort(a, tmp, l, m);
        mergeSort(a, tmp, m + 1, r);
        int i = l, j = m + 1, k = l;
        while (i <= m || j <= r) {
            tmp[k++] = (j > r || (i <= m && a[i] <= a[j])) ? a[i++] : a[j++];
            if (++count == target) {
                answer = tmp[k - 1];
            }
        }
        System.arraycopy(tmp, l, a, l, r - l + 1);
    }
}
