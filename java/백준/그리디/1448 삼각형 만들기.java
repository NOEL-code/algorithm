// 원본: python/백준/그리디/1448 삼각형 만들기.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int inputLength1 = scanner.nextInt();
        int[] straws = new int[inputLength1];
        for (int inputIndex = 0; inputIndex < straws.length; inputIndex++) {
            straws[inputIndex] = scanner.nextInt();
        }
        Arrays.sort(straws);
        int answer = -1;
        for (int i = straws.length - 1; i >= 2; i--) {
            if (straws[i] < straws[i - 1] + straws[i - 2]) {
                answer = straws[i] + straws[i - 1] + straws[i - 2];
                break;
            }
        }
        out.append(answer);
        System.out.print(out);
    }
}
