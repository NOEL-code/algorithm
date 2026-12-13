// 원본: python/백준/구현/1032 명령 프롬프트.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int fileCount = scanner.nextInt();

        // 첫 파일명을 기준으로, 다른 위치의 문자를 ?로 바꿉니다.
        char[] pattern = scanner.next().toCharArray();
        for (int i = 1; i < fileCount; i++) {
            String name = scanner.next();
            for (int j = 0; j < pattern.length; j++) {
                if (pattern[j] != name.charAt(j)) {
                    pattern[j] = '?';
                }
            }
        }
        System.out.println(new String(pattern));
    }
}
