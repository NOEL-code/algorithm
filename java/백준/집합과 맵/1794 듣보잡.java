// 원본: python/백준/집합과 맵/1794 듣보잡.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
// 변환 참고: 원본 파일명의 번호를 유지했습니다. 내용은 듣보잡(1764번) 풀이입니다.
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        Set<String> unheard = new HashSet<>();
        TreeSet<String> both = new TreeSet<>();
        for (int repeat1 = 0; repeat1 < n; repeat1++) {
            unheard.add(scanner.next());
        }
        for (int repeat2 = 0; repeat2 < m; repeat2++) {
            String name = scanner.next();
            if (unheard.contains(name)) {
                both.add(name);
            }
        }
        out.append(both.size()).append('\n');
        for (String name : both) {
            out.append(name).append('\n');
        }
        System.out.print(out);
    }
}
