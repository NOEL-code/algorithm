// 원본: python/백준/집합과 맵/9375 패션왕 신해빈.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int tests = scanner.nextInt();
        for (int repeat1 = 0; repeat1 < tests; repeat1++) {
            int n = scanner.nextInt();
            Map<String, Integer> categories = new HashMap<>();
            for (int repeat2 = 0; repeat2 < n; repeat2++) {
                scanner.next();
                String category = scanner.next();
                if (!categories.containsKey(category)) {
                    categories.put(category, 0);
                }
                categories.put(category, categories.get(category) + 1);
            }
            int combinations = 1;
            for (int count : categories.values()) {
                combinations *= count + 1;
            }
            out.append(combinations - 1).append('\n');
        }
        System.out.print(out);
    }
}
