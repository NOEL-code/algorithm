// 원본: python/백준/구현/1475 방 번호.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String roomNumber = scanner.next();
        int[] counts = new int[10];

        for (int i = 0; i < roomNumber.length(); i++) {
            // charAt(i)는 i번째 문자입니다. '0'을 빼면 숫자 값이 됩니다.
            int digit = roomNumber.charAt(i) - '0';
            counts[digit]++;
        }

        // 6과 9는 뒤집어서 쓸 수 있으므로 두 개를 한 쌍으로 셉니다.
        int sharedSets = (counts[6] + counts[9] + 1) / 2;
        counts[6] = sharedSets;
        counts[9] = sharedSets;

        int requiredSets = 0;
        for (int digit = 0; digit <= 9; digit++) {
            if (counts[digit] > requiredSets) {
                requiredSets = counts[digit];
            }
        }
        System.out.println(requiredSets);
    }
}
