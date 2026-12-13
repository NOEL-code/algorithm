// 원본: python/백준/자료구조/스택, 집합/28276 스택2.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
// 변환 참고: 원본 파일명의 번호를 유지했습니다. 내용은 스택 2(28278번) 풀이입니다.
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
            switch (scanner.nextInt()) {
                case 1:
                    stack.push(scanner.nextInt());
                    break;
                case 2:
                    if (stack.isEmpty()) {
                        out.append(-1).append('\n');
                    } else {
                        out.append(stack.pop()).append('\n');
                    }
                    break;
                case 3:
                    out.append(stack.size()).append('\n');
                    break;
                case 4:
                    if (stack.isEmpty()) {
                        out.append(1).append('\n');
                    } else {
                        out.append(0).append('\n');
                    }
                    break;
                case 5:
                    if (stack.isEmpty()) {
                        out.append(-1).append('\n');
                    } else {
                        out.append(stack.peek()).append('\n');
                    }
                    break;
            }
        }
        System.out.print(out);
    }
}
