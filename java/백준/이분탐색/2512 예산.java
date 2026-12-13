// 원본: python/백준/이분탐색/2512 예산.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int inputLength1 = scanner.nextInt();
        int[] requests = new int[inputLength1];
        for (int inputIndex = 0; inputIndex < requests.length; inputIndex++) {
            requests[inputIndex] = scanner.nextInt();
        }
        long budget = scanner.nextLong();
        int low = 0;
        int high = requests[0];
        for (int index = 0; index < requests.length; index++) {
            if (requests[index] > high) {
                high = requests[index];
            }
        }
        int answer = 0;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            long sum = 0;
            for (int request : requests) {
                sum += Math.min(request, mid);
            }
            if (sum <= budget) {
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
