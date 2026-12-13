// 원본: python/백준/수학/1789 수들의 합.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        long target = scanner.nextLong();
        long sum = 0;
        long count = 0;
        while (sum + count + 1 <= target) {
            count++;
            sum += count;
        }
        out.append(count);
        System.out.print(out);
    }
}
