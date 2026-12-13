// 원본: python/백준/자료구조/스택, 집합/9935 문자열 폭발.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        String text = scanner.next();
        String bomb = scanner.next();
        char[] stack = new char[text.length()];
        int size = 0;
        for (char ch : text.toCharArray()) {
            stack[size] = ch;
            size++;
            if (size >= bomb.length() && ch == bomb.charAt(bomb.length() - 1)) {
                boolean match = true;
                for (int j = 0; j < bomb.length(); j++) {
                    if (stack[size - bomb.length() + j] != bomb.charAt(j)) {
                        match = false;
                        break;
                    }
                }
                if (match) {
                    size -= bomb.length();
                }
            }
        }
        if (size == 0) {
            out.append("FRULA");
        } else {
            out.append(stack, 0, size);
        }
        System.out.print(out);
    }
}
