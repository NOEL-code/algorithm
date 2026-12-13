// 원본: python/백준/정렬/1461 도서관.py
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
        int capacity = scanner.nextInt();
        int farthest = 0;
        int answer = 0;
        List<Integer> left = new ArrayList<>();
        List<Integer> right = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int position = scanner.nextInt();
            farthest = Math.max(farthest, Math.abs(position));
            if (position < 0) {
                left.add(-position);
            } else {
                right.add(position);
            }
        }
        for (List<Integer> side : Arrays.asList(left, right)) {
            side.sort(Comparator.reverseOrder());
            for (int i = 0; i < side.size(); i += capacity) {
                answer += 2 * side.get(i);
            }
        }
        out.append(answer - farthest);
        System.out.print(out);
    }
}
