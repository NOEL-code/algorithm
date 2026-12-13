// 원본: python/백준/집합과 맵/Union_find/1717 집합의 표현.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        DSU dsu = new DSU(n + 1);
        for (int repeat1 = 0; repeat1 < m; repeat1++) {
            int operation = scanner.nextInt();
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            if (operation == 0) {
                dsu.union(a, b);
            } else {
                if (dsu.find(a) == dsu.find(b)) {
                    out.append("YES").append('\n');
                } else {
                    out.append("NO").append('\n');
                }
            }
        }
        System.out.print(out);
    }

    static class DSU {
        int[] parent;
        int[] size;
        DSU(int n) {
            parent = new int[n];
            size = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }
        int find(int x) {
            while (x != parent[x]) {
                parent[x] = parent[parent[x]];
                x = parent[x];
            }
            return x;
        }
        boolean union(int a, int b) {
            a = find(a);
            b = find(b);
            if (a == b) {
                return false;
            }
            if (size[a] < size[b]) {
                int temp = a;
                a = b;
                b = temp;
            }
            parent[b] = a;
            size[a] += size[b];
            return true;
        }
    }
}
