// 원본: python/백준/그리디/1744 수 묶기.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        List<Integer> positive = new ArrayList<>();
        List<Integer> negative = new ArrayList<>();
        long answer = 0;
        for (int i = 0; i < n; i++) {
            int value = scanner.nextInt();
            if (value > 1) {
                positive.add(value);
            } else if (value <= 0) {
                negative.add(value);
            } else {
                answer++;
            }
        }
        positive.sort(Comparator.reverseOrder());
        negative.sort(Comparator.naturalOrder());
        for (List<Integer> group : Arrays.asList(positive, negative)) {
            for (int i = 0; i < group.size(); i += 2) {
                if (i + 1 < group.size()) {
                    answer += (long) group.get(i) * group.get(i + 1);
                } else {
                    answer += group.get(i);
                }
            }
        }
        out.append(answer);
        System.out.print(out);
    }
}
