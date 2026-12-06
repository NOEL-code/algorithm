// 원본: python/library/sort.py

package library;

import java.io.*;
import java.util.*;

class Library_sort {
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
        int[] sample = {7, 5, 9, 0, 3, 1, 6, 2, 4, 8};
        int[] a = sample.clone();
        selectionSort(a);
        println(Arrays.toString(a));
        a = sample.clone();
        bubbleSort(a);
        println(Arrays.toString(a));
        a = sample.clone();
        insertionSort(a);
        println(Arrays.toString(a));
        println(Arrays.toString(mergeSort(sample)));
        a = sample.clone();
        quickSort(a, 0, a.length - 1);
        println(Arrays.toString(a));
        a = sample.clone();
        heapSort(a);
        println(Arrays.toString(a));
        println(Arrays.toString(heapSortQueue(sample)));
        println(Arrays.toString(countingSort(sample)));
    }

    static void swap(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }

    static void selectionSort(int[] a) {
        for (int i = 0; i < a.length; i++) {
            int min = i;
            for (int j = i + 1; j < a.length; j++) if (a[j] < a[min]) min = j;
            swap(a, i, min);
        }
    }

    static void bubbleSort(int[] a) {
        for (int end = a.length - 1; end > 0; end--)
            for (int i = 0; i < end; i++) if (a[i] > a[i + 1]) swap(a, i, i + 1);
    }

    static void insertionSort(int[] a) {
        for (int i = 1; i < a.length; i++)
            for (int j = i; j > 0 && a[j] < a[j - 1]; j--) swap(a, j, j - 1);
    }

    static int[] mergeSort(int[] a) {
        if (a.length <= 1) return a.clone();
        int mid = a.length / 2;
        return merge(
                mergeSort(Arrays.copyOfRange(a, 0, mid)),
                mergeSort(Arrays.copyOfRange(a, mid, a.length)));
    }

    static int[] merge(int[] a, int[] b) {
        int[] c = new int[a.length + b.length];
        int i = 0, j = 0, k = 0;
        while (i < a.length || j < b.length)
            c[k++] = j == b.length || i < a.length && a[i] <= b[j] ? a[i++] : b[j++];
        return c;
    }

    static void quickSort(int[] a, int l, int r) {
        if (l >= r) return;
        int i = l, j = r, pivot = a[(l + r) / 2];
        while (i <= j) {
            while (a[i] < pivot) i++;
            while (a[j] > pivot) j--;
            if (i <= j) swap(a, i++, j--);
        }
        if (l < j) quickSort(a, l, j);
        if (i < r) quickSort(a, i, r);
    }

    static void heapify(int[] a, int size, int root) {
        while (root * 2 + 1 < size) {
            int child = root * 2 + 1;
            if (child + 1 < size && a[child + 1] > a[child]) child++;
            if (a[root] >= a[child]) break;
            swap(a, root, child);
            root = child;
        }
    }

    static void heapSort(int[] a) {
        for (int i = a.length / 2 - 1; i >= 0; i--) heapify(a, a.length, i);
        for (int end = a.length - 1; end > 0; end--) {
            swap(a, 0, end);
            heapify(a, end, 0);
        }
    }

    static int[] heapSortQueue(int[] a) {
        PriorityQueue<Integer> q = new PriorityQueue<>();
        for (int x : a) q.add(x);
        int[] b = new int[a.length];
        for (int i = 0; i < b.length; i++) b[i] = q.remove();
        return b;
    }

    static int[] countingSort(int[] a) {
        if (a.length == 0) return new int[0];
        int min = Arrays.stream(a).min().getAsInt(), max = Arrays.stream(a).max().getAsInt();
        int[] count = new int[max - min + 1], b = new int[a.length];
        for (int x : a) count[x - min]++;
        int i = 0;
        for (int j = 0; j < count.length; j++) while (count[j]-- > 0) b[i++] = j + min;
        return b;
    }
}
