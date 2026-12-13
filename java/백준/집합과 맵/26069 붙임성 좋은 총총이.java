// 원본: python/백준/집합과 맵/26069 붙임성 좋은 총총이.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        Set<String> dancing = new HashSet<>();
        dancing.add("ChongChong");
        for (int repeat1 = 0; repeat1 < n; repeat1++) {
            String a = scanner.next();
            String b = scanner.next();
            if (dancing.contains(a) || dancing.contains(b)) {
                dancing.add(a);
                dancing.add(b);
            }
        }
        out.append(dancing.size());
        System.out.print(out);
    }
}
