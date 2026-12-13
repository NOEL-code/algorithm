// 원본: python/백준/구현/14719 빗물.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int height = scanner.nextInt();
        int width = scanner.nextInt();
        int[] blocks = new int[width];
        for (int i = 0; i < width; i++) {
            blocks[i] = scanner.nextInt();
        }

        int totalWater = 0;
        for (int i = 1; i < width - 1; i++) {
            // 현재 칸의 왼쪽에서 가장 높은 블록을 찾습니다.
            int leftMax = 0;
            for (int left = 0; left < i; left++) {
                if (blocks[left] > leftMax) {
                    leftMax = blocks[left];
                }
            }

            // 현재 칸의 오른쪽에서 가장 높은 블록을 찾습니다.
            int rightMax = 0;
            for (int right = i + 1; right < width; right++) {
                if (blocks[right] > rightMax) {
                    rightMax = blocks[right];
                }
            }

            // 두 벽 중 낮은 쪽 높이까지만 물이 고입니다.
            int waterLevel = Math.min(leftMax, rightMax);
            if (waterLevel > blocks[i]) {
                totalWater += waterLevel - blocks[i];
            }
        }
        System.out.println(totalWater);
    }
}
