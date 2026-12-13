// 원본: python/백준/그리디/1541 잃어버린 괄호.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        String[] groups = scanner.next().split("-");
        int answer = 0;
        for (int i = 0; i < groups.length; i++) {
            int sum = 0;
            for (String number : groups[i].split("[+]")) {
                sum += Integer.parseInt(number);
            }
            if (i == 0) {
                answer += sum;
            } else {
                answer += -sum;
            }
        }
        out.append(answer);
        System.out.print(out);
    }
}
