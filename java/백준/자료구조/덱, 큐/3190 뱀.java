// 원본: python/백준/자료구조/덱, 큐/3190 뱀.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int apples = scanner.nextInt();
        boolean[][] apple = new boolean[n][n];
        boolean[][] occupied = new boolean[n][n];
        for (int repeat1 = 0; repeat1 < apples; repeat1++) {
            apple[scanner.nextInt() - 1][scanner.nextInt() - 1] = true;
        }
        int commands = scanner.nextInt();
        Map<Integer, String> turns = new HashMap<>();
        for (int repeat2 = 0; repeat2 < commands; repeat2++) {
            turns.put(scanner.nextInt(), scanner.next());
        }
        Deque<int[]> snake = new ArrayDeque<>();
        snake.addLast(new int[] {0, 0});
        occupied[0][0] = true;
        int[] dr = {0, 1, 0, -1};
        int[] dc = {1, 0, -1, 0};
        int direction = 0;
        int time = 0;
        while (true) {
            time++;
            int[] head = snake.peekLast();
            int r = head[0] + dr[direction];
            int c = head[1] + dc[direction];
            if (r < 0 || r >= n || c < 0 || c >= n || occupied[r][c]) {
                break;
            }
            snake.addLast(new int[] {r, c});
            occupied[r][c] = true;
            if (apple[r][c]) {
                apple[r][c] = false;
            } else {
                int[] tail = snake.removeFirst();
                occupied[tail[0]][tail[1]] = false;
            }
            String turn = turns.get(time);
            if (turn != null) {
                if (turn.equals("D")) {
                    direction = (direction + (1)) % 4;
                } else {
                    direction = (direction + (3)) % 4;
                }
            }
        }
        out.append(time);
        System.out.print(out);
    }
}
