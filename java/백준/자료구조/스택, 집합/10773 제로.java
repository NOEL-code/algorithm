// 원본: python/백준/자료구조/스택, 집합/10773 제로.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        Deque<Integer> stack = new ArrayDeque<>();
        for (int repeat1 = 0; repeat1 < n; repeat1++) {
            int value = scanner.nextInt();
            if (value == 0) {
                stack.pop();
            } else {
                stack.push(value);
            }
        }
        long sum = 0;
        for (int value : stack) {
            sum += value;
        }
        out.append(sum);
        System.out.print(out);
    }
}
