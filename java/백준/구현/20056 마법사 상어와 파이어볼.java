// 원본: python/백준/구현/20056 마법사 상어와 파이어볼.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        int turns = scanner.nextInt();
        List<int[]> balls = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            balls.add(new int[] {scanner.nextInt() - 1, scanner.nextInt() - 1, scanner.nextInt(),
                scanner.nextInt(), scanner.nextInt()});
        }
        int[] dr = {-1, -1, 0, 1, 1, 1, 0, -1};
        int[] dc = {0, 1, 1, 1, 0, -1, -1, -1};
        for (int repeat1 = 0; repeat1 < turns; repeat1++) {
            Map<Integer, List<int[]>> cells = new HashMap<>();
            for (int[] ball : balls) {
                int r = Math.floorMod(ball[0] + dr[ball[4]] * (ball[3] % n), n);
                int c = Math.floorMod(ball[1] + dc[ball[4]] * (ball[3] % n), n);
                ball[0] = r;
                ball[1] = c;
                int cellNumber = r * n + c;
                if (!cells.containsKey(cellNumber)) {
                    cells.put(cellNumber, new ArrayList<>());
                }
                cells.get(cellNumber).add(ball);
            }
            balls = new ArrayList<>();
            for (List<int[]> group : cells.values()) {
                if (group.size() == 1) {
                    balls.add(group.get(0));
                    continue;
                }
                int mass = 0;
                int speed = 0;
                int parity = group.get(0)[4] % 2;
                boolean sameParity = true;
                for (int[] ball : group) {
                    mass += ball[2];
                    speed += ball[3];
                    if (ball[4] % 2 != parity) {
                        sameParity = false;
                    }
                }
                mass /= 5;
                speed /= group.size();
                if (mass == 0) {
                    continue;
                }
                int firstDirection = 1;
                if (sameParity) {
                    firstDirection = 0;
                }
                for (int direction = firstDirection; direction < 8; direction += 2) {
                    balls.add(new int[] {group.get(0)[0], group.get(0)[1], mass, speed, direction});
                }
            }
        }
        long total = 0;
        for (int[] ball : balls) {
            total += ball[2];
        }
        out.append(total);
        System.out.print(out);
    }
}
