// 원본: python/백준/그래프/최소신장트리/1197 최소 스패닝 트리.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        int[][] edges = new int[m][3];
        for (int inputRow = 0; inputRow < edges.length; inputRow++) {
            for (int inputCol = 0; inputCol < edges[inputRow].length; inputCol++) {
                edges[inputRow][inputCol] = scanner.nextInt();
            }
        }
        Arrays.sort(edges, new ValueComparator());
        DSU dsu = new DSU(n + 1);
        long cost = 0;
        for (int[] edge : edges) {
            if (dsu.union(edge[0], edge[1])) {
                cost += edge[2];
            }
        }
        out.append(cost);
        System.out.print(out);
    }

    // 정렬 기준: compare가 음수이면 first를 앞에 놓습니다.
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

    static class ValueComparator implements Comparator<int[]> {
        @Override
        public int compare(int[] first, int[] second) {
            return Integer.compare(first[2], second[2]);
        }
    }
}
