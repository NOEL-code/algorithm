// 원본: python/백준/그래프/BFS/16953 A -> B.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        long start = scanner.nextLong();
        long target = scanner.nextLong();
        int count = 1;
        while (target > start) {
            if (target % 10 == 1) {
                target /= 10;
            } else if (target % 2 == 0) {
                target /= 2;
            } else {
                break;
            }
            count++;
        }
        if (start == target) {
            out.append(count);
        } else {
            out.append(-1);
        }
        System.out.print(out);
    }
}
