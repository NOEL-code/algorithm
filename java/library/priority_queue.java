// 원본: python/library/priority_queue.py

package library;

import java.io.*;
import java.util.*;

class Library_priority_queue {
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
        MinHeap q = new MinHeap();
        q.push(3);
        q.push(1);
        q.push(2);
        println(q.peek());
        while (!q.isEmpty()) println(q.pop());
    }

    static class MinHeap {
        final List<Integer> heap = new ArrayList<>();

        boolean isEmpty() {
            return heap.isEmpty();
        }

        int peek() {
            if (heap.isEmpty()) throw new NoSuchElementException();
            return heap.get(0);
        }

        void push(int x) {
            heap.add(x);
            int i = heap.size() - 1;
            while (i > 0) {
                int p = (i - 1) / 2;
                if (heap.get(p) <= heap.get(i)) break;
                Collections.swap(heap, p, i);
                i = p;
            }
        }

        int pop() {
            int root = peek(), last = heap.remove(heap.size() - 1);
            if (!heap.isEmpty()) {
                heap.set(0, last);
                int i = 0;
                while (i * 2 + 1 < heap.size()) {
                    int child = i * 2 + 1;
                    if (child + 1 < heap.size() && heap.get(child + 1) < heap.get(child)) child++;
                    if (heap.get(i) <= heap.get(child)) break;
                    Collections.swap(heap, i, child);
                    i = child;
                }
            }
            return root;
        }
    }
}
