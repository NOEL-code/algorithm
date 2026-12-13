// 원본: python/백준/자료구조/힙/7662 이중 우선순위 큐.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int tests = scanner.nextInt();
        for (int repeat1 = 0; repeat1 < tests; repeat1++) {
            TreeMap<Integer, Integer> values = new TreeMap<>();
            int n = scanner.nextInt();
            for (int repeat2 = 0; repeat2 < n; repeat2++) {
                String command = scanner.next();
                int value = scanner.nextInt();
                if (command.equals("I")) {
                    if (!values.containsKey(value)) {
                        values.put(value, 0);
                    }
                    values.put(value, values.get(value) + 1);
                } else if (!values.isEmpty()) {
                    int key;
                    if (value == 1) {
                        key = values.lastKey();
                    } else {
                        key = values.firstKey();
                    }
                    if (values.get(key) == 1) {
                        values.remove(key);
                    } else {
                        values.put(key, values.get(key) - 1);
                    }
                }
            }
            if (values.isEmpty()) {
                out.append("EMPTY\n");
            } else {
                out.append(values.lastKey()).append(' ').append(values.firstKey()).append('\n');
            }
        }
        System.out.print(out);
    }
}
