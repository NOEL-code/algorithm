// 원본: python/백준/자료구조/트리/1991 트리 순회.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    static final StringBuilder out = new StringBuilder();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        for (int i = 0; i < n; i++) {
            int node = scanner.next().charAt(0) - 'A';
            left[node] = scanner.next().charAt(0);
            right[node] = scanner.next().charAt(0);
        }
        for (int order = 0; order < 3; order++) {
            traverse('A', order);
            out.append('\n');
        }
        System.out.print(out);
    }

    static char[] left = new char[26];
    static char[] right = new char[26];
    static void traverse(char node, int order) {
        if (node == '.') {
            return;
        }
        if (order == 0) {
            out.append(node);
        }
        traverse(left[node - 'A'], order);
        if (order == 1) {
            out.append(node);
        }
        traverse(right[node - 'A'], order);
        if (order == 2) {
            out.append(node);
        }
    }
}
