// 원본: python/백준/자료구조/스택, 집합/12789 도키도키 간식드리미.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int next = 1;
        Deque<Integer> stack = new ArrayDeque<>();
        for (int repeat1 = 0; repeat1 < n; repeat1++) {
            int student = scanner.nextInt();
            if (student == next) {
                next++;
            } else {
                stack.push(student);
            }
            while (!stack.isEmpty() && stack.peek() == next) {
                stack.pop();
                next++;
            }
        }
        if (stack.isEmpty()) {
            out.append("Nice");
        } else {
            out.append("Sad");
        }
        System.out.print(out);
    }
}
