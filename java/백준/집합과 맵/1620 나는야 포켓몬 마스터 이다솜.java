// 원본: python/백준/집합과 맵/1620 나는야 포켓몬 마스터 이다솜.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        String[] names = new String[n + 1];
        Map<String, Integer> ids = new HashMap<>();
        for (int i = 1; i <= n; i++) {
            names[i] = scanner.next();
            ids.put(names[i], i);
        }
        for (int repeat1 = 0; repeat1 < m; repeat1++) {
            String query = scanner.next();
            if (Character.isDigit(query.charAt(0))) {
                out.append(names[Integer.parseInt(query)]);
            } else {
                out.append(ids.get(query));
            }
            out.append('\n');
        }
        System.out.print(out);
    }
}
