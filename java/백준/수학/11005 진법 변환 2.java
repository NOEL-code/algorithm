// 원본: python/백준/수학/11005 진법 변환 2.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        out.append(Long.toString(scanner.nextLong(), scanner.nextInt()).toUpperCase(Locale.ROOT));
        System.out.print(out);
    }
}
