// 원본: python/백준/투포인터/20922 겹치는 건 싫어.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int limit = scanner.nextInt();
        int[] values = new int[n];
        for (int inputIndex = 0; inputIndex < values.length; inputIndex++) {
            values[inputIndex] = scanner.nextInt();
        }
        int[] counts = new int[100001];
        int left = 0;
        int answer = 0;
        for (int right = 0; right < n; right++) {
            counts[values[right]]++;
            while (counts[values[right]] > limit) {
                counts[values[left]]--;
                left++;
            }
            answer = Math.max(answer, right - left + 1);
        }
        out.append(answer);
        System.out.print(out);
    }
}
