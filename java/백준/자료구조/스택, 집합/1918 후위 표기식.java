// 원본: python/백준/자료구조/스택, 집합/1918 후위 표기식.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        String expression = scanner.next();
        Deque<Character> operators = new ArrayDeque<>();
        for (char ch : expression.toCharArray()) {
            if (Character.isLetter(ch)) {
                out.append(ch);
            } else if (ch == '(') {
                operators.push(ch);
            } else if (ch == ')') {
                while (operators.peek() != '(') {
                    out.append(operators.pop());
                }
                operators.pop();
            } else {
                while (!operators.isEmpty() && priority(operators.peek()) >= priority(ch)) {
                    out.append(operators.pop());
                }
                operators.push(ch);
            }
        }
        while (!operators.isEmpty()) {
            out.append(operators.pop());
        }
        System.out.print(out);
    }

    static int priority(char ch) {
        if (ch == '+' || ch == '-') {
            if (ch == '(') {
                return 0;
            } else {
                return (1);
            }
        } else {
            if (ch == '(') {
                return 0;
            } else {
                return (2);
            }
        }
    }
}
