// 원본: python/백준/수학/2869 달팽이는 올라가고 싶다.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        long up = scanner.nextLong();
        long down = scanner.nextLong();
        long height = scanner.nextLong();
        out.append((height - down + up - down - 1) / (up - down));
        System.out.print(out);
    }
}
