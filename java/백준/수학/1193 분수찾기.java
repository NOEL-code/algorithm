// 원본: python/백준/수학/1193 분수찾기.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        int diagonal = 1;
        while (number > diagonal) {
            number -= diagonal;
            diagonal++;
        }
        int numerator;
        if (diagonal % 2 == 0) {
            numerator = number;
        } else {
            numerator = diagonal - number + 1;
        }
        out.append(numerator).append('/').append(diagonal + 1 - numerator);
        System.out.print(out);
    }
}
