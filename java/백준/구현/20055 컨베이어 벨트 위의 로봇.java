// 원본: python/백준/구현/20055 컨베이어 벨트 위의 로봇.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int limit = scanner.nextInt();
        int[] belt = new int[2 * n];
        for (int inputIndex = 0; inputIndex < belt.length; inputIndex++) {
            belt[inputIndex] = scanner.nextInt();
        }
        boolean[] robots = new boolean[n];
        int step = 0;
        while (true) {
            step++;
            int last = belt[2 * n - 1];
            System.arraycopy(belt, 0, belt, 1, 2 * n - 1);
            belt[0] = last;
            System.arraycopy(robots, 0, robots, 1, n - 1);
            robots[0] = false;
            robots[n - 1] = false;
            for (int i = n - 2; i >= 0; i--) {
                if (robots[i] && !robots[i + 1] && belt[i + 1] > 0) {
                    robots[i] = false;
                    robots[i + 1] = true;
                    belt[i + 1]--;
                }
            }
            robots[n - 1] = false;
            if (belt[0] > 0) {
                robots[0] = true;
                belt[0]--;
            }
            int zeros = 0;
            for (int value : belt) {
                if (value == 0) {
                    zeros++;
                }
            }
            if (zeros >= limit) {
                break;
            }
        }
        out.append(step);
        System.out.print(out);
    }
}
