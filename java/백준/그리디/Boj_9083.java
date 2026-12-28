// 원본: python/백준/그리디/9083 셔틀버스.py

package 백준.그리디;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.StringTokenizer;
import java.util.TreeMap;

public class Boj_9083 {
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
        int t = in.nextInt();
        while (t-- > 0) {
            int d = in.nextInt(), a = in.nextInt();
            List<int[]> bus = new ArrayList<>();
            for (int i = 0; i < a; i++) {
                bus.add(new int[] {minutes(in.next()), 0});
            }
            int b = in.nextInt();
            for (int i = 0; i < b; i++) {
                bus.add(new int[] {minutes(in.next()), 1});
            }
            bus.sort(Comparator.comparingInt(x -> x[0]));
            List<TreeMap<Integer, Integer>> ready = Arrays.asList(new TreeMap<>(), new TreeMap<>());
            int count = 0;
            for (int[] event : bus) {
                int time = event[0], side = event[1];
                TreeMap<Integer, Integer> here = ready.get(side), there = ready.get(1 - side);
                Integer available = here.floorKey(time);
                if (available != null) {
                    removeTime(here, available);
                } else {
                    available = there.isEmpty() ? null : there.firstKey();
                    if (available != null && available + d <= time) {
                        removeTime(there, available);
                    } else {
                        count++;
                    }
                }
                there.merge(time + d, 1, Integer::sum);
            }
            println(count);
        }
    }

    static int minutes(String s) {
        String[] p = s.split(":");
        return Integer.parseInt(p[0]) * 60 + Integer.parseInt(p[1]);
    }

    static void removeTime(TreeMap<Integer, Integer> m, int k) {
        if (m.get(k) == 1) {
            m.remove(k);
        } else {
            m.put(k, m.get(k) - 1);
        }
    }
}
