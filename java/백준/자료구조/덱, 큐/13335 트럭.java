// 원본: python/백준/자료구조/덱, 큐/13335 트럭.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int length = scanner.nextInt();
        int limit = scanner.nextInt();
        int[] trucks = new int[n];
        for (int inputIndex = 0; inputIndex < trucks.length; inputIndex++) {
            trucks[inputIndex] = scanner.nextInt();
        }
        Deque<int[]> bridge = new ArrayDeque<>();
        int time = 0;
        int weight = 0;
        int next = 0;
        while (next < n || !bridge.isEmpty()) {
            time++;
            if (!bridge.isEmpty() && bridge.peekFirst()[1] == time) {
                weight -= bridge.removeFirst()[0];
            }
            if (next < n && weight + trucks[next] <= limit) {
                weight += trucks[next];
                bridge.addLast(new int[] {trucks[next], time + length});
                next++;
            }
        }
        out.append(time);
        System.out.print(out);
    }
}
