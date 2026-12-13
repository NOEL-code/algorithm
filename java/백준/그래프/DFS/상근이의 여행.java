// 원본: python/백준/그래프/DFS/상근이의 여행.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int tests = scanner.nextInt();
        for (int repeat1 = 0; repeat1 < tests; repeat1++) {
            int n = scanner.nextInt();
            int m = scanner.nextInt();
            for (int repeat2 = 0; repeat2 < m; repeat2++) {
                scanner.nextInt();
                scanner.nextInt();
            }
            out.append(n - 1).append('\n');
        }
        System.out.print(out);
    }
}
