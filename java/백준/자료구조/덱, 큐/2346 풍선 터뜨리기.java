// 원본: python/백준/자료구조/덱, 큐/2346 풍선 터뜨리기.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        Deque<int[]> balloons = new ArrayDeque<>();
        for (int i = 1; i <= n; i++) {
            balloons.addLast(new int[] {i, scanner.nextInt()});
        }
        while (!balloons.isEmpty()) {
            int[] balloon = balloons.removeFirst();
            out.append(balloon[0]).append(' ');
            if (balloons.isEmpty()) {
                break;
            }
            int steps = balloon[1];
            if (steps > 0) {
                steps = (steps - 1) % balloons.size();
                for (int repeat1 = 0; repeat1 < steps; repeat1++) {
                    balloons.addLast(balloons.removeFirst());
                }
            } else {
                steps = -steps % balloons.size();
                for (int repeat2 = 0; repeat2 < steps; repeat2++) {
                    balloons.addFirst(balloons.removeLast());
                }
            }
        }
        System.out.print(out);
    }
}
