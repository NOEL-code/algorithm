// 원본: python/백준/그리디/13305 주유소.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] distances = new int[n - 1];
        for (int inputIndex = 0; inputIndex < distances.length; inputIndex++) {
            distances[inputIndex] = scanner.nextInt();
        }
        int[] prices = new int[n];
        for (int inputIndex = 0; inputIndex < prices.length; inputIndex++) {
            prices[inputIndex] = scanner.nextInt();
        }
        long total = 0;
        long cheapest = prices[0];
        for (int i = 0; i < n - 1; i++) {
            cheapest = Math.min(cheapest, prices[i]);
            total += cheapest * distances[i];
        }
        out.append(total);
        System.out.print(out);
    }
}
