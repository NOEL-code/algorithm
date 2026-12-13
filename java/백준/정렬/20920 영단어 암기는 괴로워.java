// 원본: python/백준/정렬/20920 영단어 암기는 괴로워.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int minLength = scanner.nextInt();
        Map<String, Integer> counts = new HashMap<>();
        for (int i = 0; i < n; i++) {
            String word = scanner.next();
            if (word.length() >= minLength) {
                if (!counts.containsKey(word)) {
                    counts.put(word, 0);
                }
                counts.put(word, counts.get(word) + 1);
            }
        }
        List<String> words = new ArrayList<>(counts.keySet());
        words.sort(new WordComparator(counts));
        for (String word : words) {
            out.append(word).append('\n');
        }
        System.out.print(out);
    }

    // 정렬 기준: compare가 음수이면 first를 앞에 놓습니다.
    static class WordComparator implements Comparator<String> {
        Map<String, Integer> counts;
        WordComparator(Map<String, Integer> counts) {
            this.counts = counts;
        }
        @Override
        public int compare(String first, String second) {
            int firstCount = counts.get(first);
            int secondCount = counts.get(second);
            if (firstCount != secondCount) {
                return Integer.compare(secondCount, firstCount);
            }
            if (first.length() != second.length()) {
                return Integer.compare(second.length(), first.length());
            }
            return first.compareTo(second);
        }
    }
}
