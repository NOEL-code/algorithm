// 원본: python/백준/집합과 맵/11723 집합.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int commandCount = scanner.nextInt();
        boolean[] contains = new boolean[21];
        StringBuilder output = new StringBuilder();

        for (int i = 0; i < commandCount; i++) {
            String command = scanner.next();
            if (command.equals("all")) {
                for (int number = 1; number <= 20; number++) {
                    contains[number] = true;
                }
            } else if (command.equals("empty")) {
                for (int number = 1; number <= 20; number++) {
                    contains[number] = false;
                }
            } else {
                int number = scanner.nextInt();
                if (command.equals("add")) {
                    contains[number] = true;
                } else if (command.equals("remove")) {
                    contains[number] = false;
                } else if (command.equals("toggle")) {
                    if (contains[number]) {
                        contains[number] = false;
                    } else {
                        contains[number] = true;
                    }
                } else if (command.equals("check")) {
                    if (contains[number]) {
                        output.append(1).append('\n');
                    } else {
                        output.append(0).append('\n');
                    }
                }
            }
        }
        System.out.print(output);
    }
}
