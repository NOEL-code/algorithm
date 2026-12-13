// 원본: python/백준/백트래킹/16987 계란으로 계란치기.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
// 변환 참고: 빈 원본에 계란 내구도를 복원하는 백트래킹을 구현했습니다.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        durability = new int[n];
        weight = new int[n];
        for (int i = 0; i < n; i++) {
            durability[i] = scanner.nextInt();
            weight[i] = scanner.nextInt();
        }
        hit(0);
        out.append(answer);
        System.out.print(out);
    }

    static int[] durability;
    static int[] weight;
    static int answer;
    static void hit(int index) {
        if (index == durability.length) {
            int broken = 0;
            for (int value : durability) {
                if (value <= 0) {
                    broken++;
                }
            }
            answer = Math.max(answer, broken);
            return;
        }
        if (durability[index] <= 0) {
            hit(index + 1);
            return;
        }
        boolean attacked = false;
        for (int other = 0; other < durability.length; other++) {
            if (other != index && durability[other] > 0) {
                attacked = true;
                durability[index] -= weight[other];
                durability[other] -= weight[index];
                hit(index + 1);
                durability[index] += weight[other];
                durability[other] += weight[index];
            }
        }
        if (!attacked) {
            hit(index + 1);
        }
    }
}
