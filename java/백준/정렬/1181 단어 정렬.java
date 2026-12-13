// 원본: python/백준/정렬/1181 단어 정렬.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Comparator;
import java.util.Scanner;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        TreeSet<String> words = new TreeSet<>(new WordComparator());
        for (int repeat1 = 0; repeat1 < n; repeat1++) {
            words.add(scanner.next());
        }
        for (String word : words) {
            out.append(word).append('\n');
        }
        System.out.print(out);
    }

    // 정렬 기준: compare가 음수이면 first를 앞에 놓습니다.
    static class WordComparator implements Comparator<String> {
        @Override
        public int compare(String first, String second) {
            if (first.length() != second.length()) {
                return Integer.compare(first.length(), second.length());
            }
            return first.compareTo(second);
        }
    }
}
