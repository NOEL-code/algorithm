// 원본: python/백준/부르트 포스/19532 수학은 비대면강의입니다.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
// 변환 참고: 원본에 연속으로 있던 두 풀이를 하나로 정리하여 입력을 한 번만 읽습니다.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        long a = scanner.nextLong();
        long b = scanner.nextLong();
        long c = scanner.nextLong();
        long d = scanner.nextLong();
        long e = scanner.nextLong();
        long f = scanner.nextLong();
        long determinant = a * e - b * d;
        out.append((c * e - b * f) / determinant).append(' ').append((a * f - c * d) / determinant);
        System.out.print(out);
    }
}
