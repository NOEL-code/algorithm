// 원본: python/백준/투포인터/30804 과일 탕후루.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] fruits = new int[n];
        for (int inputIndex = 0; inputIndex < fruits.length; inputIndex++) {
            fruits[inputIndex] = scanner.nextInt();
        }
        Map<Integer, Integer> counts = new HashMap<>();
        int left = 0;
        int answer = 0;
        for (int right = 0; right < n; right++) {
            if (!counts.containsKey(fruits[right])) {
                counts.put(fruits[right], 0);
            }
            counts.put(fruits[right], counts.get(fruits[right]) + 1);
            while (counts.size() > 2) {
                int value = fruits[left];
                left++;
                int count = counts.get(value) - 1;
                if (count == 0) {
                    counts.remove(value);
                } else {
                    counts.put(value, count);
                }
            }
            answer = Math.max(answer, right - left + 1);
        }
        out.append(answer);
        System.out.print(out);
    }
}
