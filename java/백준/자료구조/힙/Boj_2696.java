package 백준.자료구조.힙;

import java.io.*;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Boj_2696 {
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
    }

    static void solve() throws Exception {
        int T = in.nextInt();

        for(int i = 0; i < T; i++){
            int n = in.nextInt();

            PriorityQueue<Integer> minHeap = new PriorityQueue<>();
            PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());

            println((n + 1) / 2);
            int count = 0;

            for(int j = 0; j < n; j++){

                int num = in.nextInt();

                // 1. 두 힙의 크기 균형 유지
                if (maxHeap.size() == minHeap.size()) {
                    maxHeap.offer(num);
                } else {
                    minHeap.offer(num);
                }

                if(!minHeap.isEmpty() && minHeap.peek() < maxHeap.peek()){
                    int max = minHeap.poll();
                    int min = maxHeap.poll();

                    maxHeap.offer(max);
                    minHeap.offer(min);
                }
                if (j % 2 == 0) {
                    out.append(maxHeap.peek());
                    count++;

                    // 10개마다 또는 마지막에 줄바꿈
                    if (count % 10 == 0 || j == n - 1) {
                        out.append('\n');
                    } else {
                        out.append(' ');
                    }
                }

            }
        }

    }
}
