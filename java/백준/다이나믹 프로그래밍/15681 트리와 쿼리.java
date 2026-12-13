// 원본: python/백준/다이나믹 프로그래밍/15681 트리와 쿼리.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int root = scanner.nextInt();
        int queries = scanner.nextInt();
        List<List<Integer>> tree = graph(n);
        for (int i = 1; i < n; i++) {
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            tree.get(a).add(b);
            tree.get(b).add(a);
        }
        int[] parent = new int[n + 1];
        int[] order = new int[n];
        int[] size = new int[n + 1];
        Arrays.fill(size, 1);
        int count = 1;
        order[0] = root;
        parent[root] = -1;
        for (int i = 0; i < count; i++) {
            for (int next : tree.get(order[i])) {
                if (next != parent[order[i]]) {
                    parent[next] = order[i];
                    order[count] = next;
                    count++;
                }
            }
        }
        for (int i = n - 1; i > 0; i--) {
            size[parent[order[i]]] += size[order[i]];
        }
        for (int repeat1 = 0; repeat1 < queries; repeat1++) {
            out.append(size[scanner.nextInt()]).append('\n');
        }
        System.out.print(out);
    }

    static List<List<Integer>> graph(int n) {
        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            result.add(new ArrayList<>());
        }
        return result;
    }
}
