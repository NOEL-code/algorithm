// 원본: python/백준/자료구조/힙/21939 문제 추천 시스템.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        TreeSet<int[]> problems = new TreeSet<>(new PairComparator());
        Map<Integer, Integer> levels = new HashMap<>();
        int n = scanner.nextInt();
        for (int repeat1 = 0; repeat1 < n; repeat1++) {
            int id = scanner.nextInt();
            int level = scanner.nextInt();
            problems.add(new int[] {id, level});
            levels.put(id, level);
        }
        int m = scanner.nextInt();
        for (int repeat2 = 0; repeat2 < m; repeat2++) {
            String command = scanner.next();
            int value = scanner.nextInt();
            if (command.equals("recommend")) {
                if (value == 1) {
                    out.append(problems.last()[0]).append('\n');
                } else {
                    out.append(problems.first()[0]).append('\n');
                }
            } else {
                Integer old = levels.remove(value);
                if (old != null) {
                    problems.remove(new int[] {value, old});
                }
                if (command.equals("add")) {
                    int level = scanner.nextInt();
                    levels.put(value, level);
                    problems.add(new int[] {value, level});
                }
            }
        }
        System.out.print(out);
    }

    // 정렬 기준: compare가 음수이면 first를 앞에 놓습니다.
    static class PairComparator implements Comparator<int[]> {
        @Override
        public int compare(int[] first, int[] second) {
            if (first[1] != second[1]) {
                return Integer.compare(first[1], second[1]);
            }
            return Integer.compare(first[0], second[0]);
        }
    }
}
