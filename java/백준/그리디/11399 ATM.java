// 원본: python/백준/그리디/11399 ATM.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int inputLength1 = scanner.nextInt();
        int[] times = new int[inputLength1];
        for (int inputIndex = 0; inputIndex < times.length; inputIndex++) {
            times[inputIndex] = scanner.nextInt();
        }
        Arrays.sort(times);
        long total = 0;
        long waiting = 0;
        for (int time : times) {
            waiting += time;
            total += waiting;
        }
        out.append(total);
        System.out.print(out);
    }
}
