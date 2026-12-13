// 원본: python/백준/수학/2745 진법 변환.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        String number = scanner.next();
        out.append(Long.parseLong(number, scanner.nextInt()));
        System.out.print(out);
    }
}
