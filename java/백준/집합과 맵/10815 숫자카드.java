// 원본: python/백준/집합과 맵/10815 숫자카드.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        Set<Integer> cards = new HashSet<>();
        for (int repeat1 = 0; repeat1 < n; repeat1++) {
            cards.add(scanner.nextInt());
        }
        int m = scanner.nextInt();
        for (int repeat2 = 0; repeat2 < m; repeat2++) {
            if (cards.contains(scanner.nextInt())) {
                out.append(1).append(' ');
            } else {
                out.append(0).append(' ');
            }
        }
        System.out.print(out);
    }
}
