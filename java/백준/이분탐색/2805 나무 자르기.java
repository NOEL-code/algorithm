// 원본: python/백준/이분탐색/2805 나무 자르기.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        long target = scanner.nextLong();
        int[] trees = new int[n];
        for (int inputIndex = 0; inputIndex < trees.length; inputIndex++) {
            trees[inputIndex] = scanner.nextInt();
        }
        long low = 0;
        long high = trees[0];
        for (int index = 0; index < trees.length; index++) {
            if (trees[index] > high) {
                high = trees[index];
            }
        }
        long answer = 0;
        while (low <= high) {
            long mid = (low + high) / 2;
            long wood = 0;
            for (int tree : trees) {
                wood += Math.max(0, tree - mid);
            }
            if (wood >= target) {
                answer = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        out.append(answer);
        System.out.print(out);
    }
}
