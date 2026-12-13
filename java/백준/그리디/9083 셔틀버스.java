// 원본: python/백준/그리디/9083 셔틀버스.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int tests = scanner.nextInt();
        for (int repeat1 = 0; repeat1 < tests; repeat1++) {
            int duration = scanner.nextInt();
            List<int[]> departures = new ArrayList<>();
            for (int station = 0; station < 2; station++) {
                int count = scanner.nextInt();
                for (int i = 0; i < count; i++) {
                    String[] time = scanner.next().split(":");
                    departures.add(new int[] {
                        Integer.parseInt(time[0]) * 60 + Integer.parseInt(time[1]), station});
                }
            }
            departures.sort(new ValueComparator());
            List<TreeMap<Integer, Integer>> ready = Arrays.asList(new TreeMap<>(), new TreeMap<>());
            int buses = 0;
            for (int[] departure : departures) {
                int time = departure[0];
                int from = departure[1];
                int to = 1 - from;
                Integer available = ready.get(from).floorKey(time);
                if (available != null) {
                    removeOne(ready.get(from), available);
                } else if (!ready.get(to).isEmpty()
                    && ready.get(to).firstKey() + duration <= time) {
                    removeOne(ready.get(to), ready.get(to).firstKey());
                } else {
                    buses++;
                }
                if (!ready.get(to).containsKey(time + duration)) {
                    ready.get(to).put(time + duration, 0);
                }
                ready.get(to).put(time + duration, ready.get(to).get(time + duration) + 1);
            }
            out.append(buses).append('\n');
        }
        System.out.print(out);
    }

    static void removeOne(TreeMap<Integer, Integer> map, int key) {
        if (map.get(key) == 1) {
            map.remove(key);
        } else {
            map.put(key, map.get(key) - 1);
        }
    }

    // 정렬 기준: compare가 음수이면 first를 앞에 놓습니다.
    static class ValueComparator implements Comparator<int[]> {
        @Override
        public int compare(int[] first, int[] second) {
            return Integer.compare(first[0], second[0]);
        }
    }
}
