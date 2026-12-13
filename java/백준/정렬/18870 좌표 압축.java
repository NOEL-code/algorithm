// 원본: python/백준/정렬/18870 좌표 압축.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int inputLength1 = scanner.nextInt();
        int[] values = new int[inputLength1];
        for (int inputIndex = 0; inputIndex < values.length; inputIndex++) {
            values[inputIndex] = scanner.nextInt();
        }
        int[] sorted = values.clone();
        Arrays.sort(sorted);
        Map<Integer, Integer> ranks = new HashMap<>();
        for (int value : sorted) {
            if (!ranks.containsKey(value)) {
                ranks.put(value, ranks.size());
            }
        }
        for (int value : values) {
            out.append(ranks.get(value)).append(' ');
        }
        System.out.print(out);
    }
}
