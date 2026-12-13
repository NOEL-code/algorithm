// 원본: python/백준/투포인터/trie.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
// 변환 참고: 원본이 빈 파일이고 문제 번호·입출력 규격이 없어 제출용 풀이 대신 Trie 자료구조 예제를
// 제공합니다.
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        // 원본이 빈 파일입니다. 입출력 규격이 없어 아래 재사용 가능한 Trie만 제공합니다.
        System.out.print(out);
    }

    static class Trie {
        static class Node {
            Map<Character, Node> children = new HashMap<>();
            boolean terminal;
        }
        private final Node root = new Node();
        void insert(String word) {
            Node node = root;
            for (char ch : word.toCharArray()) {
                if (!node.children.containsKey(ch)) {
                    node.children.put(ch, new Node());
                }
                node = node.children.get(ch);
            }
            node.terminal = true;
        }
        boolean contains(String word) {
            Node node = find(word);
            return node != null && node.terminal;
        }
        boolean startsWith(String prefix) {
            return find(prefix) != null;
        }
        private Node find(String text) {
            Node node = root;
            for (char ch : text.toCharArray()) {
                node = node.children.get(ch);
                if (node == null) {
                    return null;
                }
            }
            return node;
        }
    }
}
