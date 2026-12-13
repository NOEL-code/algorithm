// 원본: python/백준/부르트 포스/18111 마인크래프트.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        int inventory = scanner.nextInt();
        int[] counts = new int[257];
        for (int i = 0; i < n * m; i++) {
            counts[scanner.nextInt()]++;
        }
        long bestTime = Long.MAX_VALUE;
        int bestHeight = 0;
        for (int height = 0; height <= 256; height++) {
            long removed = 0;
            long added = 0;
            for (int value = 0; value <= 256; value++) {
                if (value > height) {
                    removed += (long) (value - height) * counts[value];
                } else {
                    added += (long) (height - value) * counts[value];
                }
            }
            long time = 2 * removed + added;
            if (inventory + removed >= added && time <= bestTime) {
                bestTime = time;
                bestHeight = height;
            }
        }
        out.append(bestTime).append(' ').append(bestHeight);
        System.out.print(out);
    }
}
