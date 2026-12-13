// 원본: python/백준/이분탐색/2110 공유기 설치.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
// 변환 참고: 미완성 원본에 거리 기준 이분 탐색을 구현했습니다.
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int routers = scanner.nextInt();
        int[] houses = new int[n];
        for (int inputIndex = 0; inputIndex < houses.length; inputIndex++) {
            houses[inputIndex] = scanner.nextInt();
        }
        Arrays.sort(houses);
        int low = 1;
        int high = houses[n - 1] - houses[0];
        int answer = 0;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int count = 1;
            int last = houses[0];
            for (int house : houses) {
                if (house - last >= mid) {
                    count++;
                    last = house;
                }
            }
            if (count >= routers) {
                answer = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        out.append(answer);
        System.out.print(out);
    }
}
