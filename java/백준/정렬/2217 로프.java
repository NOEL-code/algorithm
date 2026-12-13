// 원본: python/백준/정렬/2217 로프.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int inputLength1 = scanner.nextInt();
        int[] ropes = new int[inputLength1];
        for (int inputIndex = 0; inputIndex < ropes.length; inputIndex++) {
            ropes[inputIndex] = scanner.nextInt();
        }
        Arrays.sort(ropes);
        int answer = 0;
        for (int i = 0; i < ropes.length; i++) {
            answer = Math.max(answer, ropes[i] * (ropes.length - i));
        }
        out.append(answer);
        System.out.print(out);
    }
}
