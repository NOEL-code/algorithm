// 원본: python/백준/집합과 맵/25192 인사성 밝은 곰곰이.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int count = 0;
        Set<String> greeted = new HashSet<>();
        for (int repeat1 = 0; repeat1 < n; repeat1++) {
            String name = scanner.next();
            if (name.equals("ENTER")) {
                greeted.clear();
            } else if (greeted.add(name)) {
                count++;
            }
        }
        out.append(count);
        System.out.print(out);
    }
}
