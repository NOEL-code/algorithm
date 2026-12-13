// 원본: python/백준/이분탐색/1072 게임.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
// 변환 참고: 승률 계산을 정수 연산으로 바꾸어 부동소수점 오차를 방지했습니다.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        long games = scanner.nextLong();
        long wins = scanner.nextLong();
        long rate = wins * 100 / games;
        if (rate >= 99) {
            out.append(-1);
        } else {
            long low = 1;
            long high = 1_000_000_000L;
            while (low < high) {
                long mid = (low + high) / 2;
                if ((wins + mid) * 100 / (games + mid) > rate) {
                    high = mid;
                } else {
                    low = mid + 1;
                }
            }
            out.append(low);
        }
        System.out.print(out);
    }
}
