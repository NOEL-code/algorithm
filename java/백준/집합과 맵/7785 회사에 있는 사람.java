// 원본: python/백준/집합과 맵/7785 회사에 있는 사람.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Comparator;
import java.util.Scanner;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        TreeSet<String> present = new TreeSet<>(Comparator.reverseOrder());
        for (int repeat1 = 0; repeat1 < n; repeat1++) {
            String name = scanner.next();
            String action = scanner.next();
            if (action.equals("enter")) {
                present.add(name);
            } else {
                present.remove(name);
            }
        }
        for (String name : present) {
            out.append(name).append('\n');
        }
        System.out.print(out);
    }
}
