// 원본: python/백준/집합과 맵/17219 비밀번호 찾기.py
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
        Map<String, String> passwords = new HashMap<>();
        for (int repeat1 = 0; repeat1 < n; repeat1++) {
            passwords.put(scanner.next(), scanner.next());
        }
        for (int repeat2 = 0; repeat2 < m; repeat2++) {
            out.append(passwords.get(scanner.next())).append('\n');
        }
        System.out.print(out);
    }
}
