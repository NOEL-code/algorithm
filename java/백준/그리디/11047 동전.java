// 원본: python/백준/그리디/11047 동전.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int target = scanner.nextInt();
        int[] coins = new int[n];
        for (int inputIndex = 0; inputIndex < coins.length; inputIndex++) {
            coins[inputIndex] = scanner.nextInt();
        }
        int count = 0;
        for (int i = n - 1; i >= 0; i--) {
            count += target / coins[i];
            target %= coins[i];
        }
        out.append(count);
        System.out.print(out);
    }
}
