// 원본: python/백준/부르트 포스/2839 설탕배달.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int sugar = scanner.nextInt();
        int bags = 0;
        while (sugar >= 0 && sugar % 5 != 0) {
            sugar -= 3;
            bags++;
        }
        if (sugar < 0) {
            out.append(-1);
        } else {
            out.append(bags + sugar / 5);
        }
        System.out.print(out);
    }
}
