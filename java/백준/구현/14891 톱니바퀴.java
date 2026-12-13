// 원본: python/백준/구현/14891 톱니바퀴.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        char[][] wheels = new char[4][];
        for (int i = 0; i < 4; i++) {
            wheels[i] = scanner.next().toCharArray();
        }
        int commands = scanner.nextInt();
        for (int repeat1 = 0; repeat1 < commands; repeat1++) {
            int index = scanner.nextInt() - 1;
            int direction = scanner.nextInt();
            int[] turns = new int[4];
            turns[index] = direction;
            for (int i = index - 1; i >= 0 && wheels[i][2] != wheels[i + 1][6]; i--) {
                turns[i] = -turns[i + 1];
            }
            for (int i = index + 1; i < 4 && wheels[i - 1][2] != wheels[i][6]; i++) {
                turns[i] = -turns[i - 1];
            }
            for (int i = 0; i < 4; i++) {
                if (turns[i] != 0) {
                    char[] rotated = new char[8];
                    for (int j = 0; j < 8; j++) {
                        rotated[(j + turns[i] + 8) % 8] = wheels[i][j];
                    }
                    wheels[i] = rotated;
                }
            }
        }
        int score = 0;
        for (int i = 0; i < 4; i++) {
            if (wheels[i][0] == '1') {
                score += 1 << i;
            }
        }
        out.append(score);
        System.out.print(out);
    }
}
