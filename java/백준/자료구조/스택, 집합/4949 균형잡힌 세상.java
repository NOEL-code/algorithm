// 원본: python/백준/자료구조/스택, 집합/4949 균형잡힌 세상.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {
    public static void main(String[] args) throws Exception {
        StringBuilder out = new StringBuilder();
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String line;
        while ((line = reader.readLine()) != null && !line.equals(".")) {
            Deque<Character> stack = new ArrayDeque<>();
            boolean valid = true;
            for (char ch : line.toCharArray()) {
                if (ch == '(' || ch == '[') {
                    stack.push(ch);
                } else if (ch == ')' || ch == ']') {
                    char openingBracket;
                    if (ch == ')') {
                        openingBracket = '(';
                    } else {
                        openingBracket = '[';
                    }
                    if (stack.isEmpty() || stack.pop() != (openingBracket)) {
                        valid = false;
                        break;
                    }
                }
            }
            if (valid && stack.isEmpty()) {
                out.append("yes").append('\n');
            } else {
                out.append("no").append('\n');
            }
        }
        System.out.print(out);
    }
}
