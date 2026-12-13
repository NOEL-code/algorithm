import java.util.Arrays;
import java.util.Comparator;

/** 유니온 파인드: 집합 합치기/같은 집합 판별. 크루스칼: 최소 신장 트리. */
public class UnionFind {
    private final int[] parent;
    private final int[] size;

    public UnionFind(int n) {
        parent = new int[n + 1];
        size = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
    }

    public int find(int node) {
        // 경로 압축: 조상을 건너뛰며 트리를 낮춘다.
        while (node != parent[node]) {
            parent[node] = parent[parent[node]];
            node = parent[node];
        }
        return node;
    }

    /** 합쳐졌으면 true, 이미 같은 집합이면 false. 연산당 상각 O(α(N)). */
    public boolean union(int a, int b) {
        a = find(a);
        b = find(b);
        if (a == b) {
            return false;
        }
        if (size[a] < size[b]) { // 작은 트리를 큰 트리에 붙인다.
            int temp = a;
            a = b;
            b = temp;
        }
        parent[b] = a;
        size[a] += size[b];
        return true;
    }

    /**
     * 정점 1~n(n >= 1), 무방향 edges = {{비용, 정점A, 정점B}, ...}.
     * 최소 신장 트리 비용. 연결 불가능하면 null(Python None). O(E log E).
     * 최단 경로가 아니라 모든 정점을 연결하는 총 간선 비용을 최소화한다.
     */
    public static Long kruskal(int n, int[][] edges) {
        UnionFind uf = new UnionFind(n);
        int[][] sorted = edges.clone(); // 원본 간선 순서는 유지
        Arrays.sort(sorted, new EdgeComparator());
        long total = 0;
        int selected = 0;
        for (int[] edge : sorted) {
            if (uf.union(edge[1], edge[2])) {
                total += edge[0];
                selected++;
                if (selected == n - 1) {
                    break;
                }
            }
        }
        if (selected == n - 1) {
            return Long.valueOf(total);
        } else {
            return null;
        }
    }

    public static void main(String[] args) {
        UnionFind uf = new UnionFind(4);
        uf.union(1, 2);
        System.out.println(uf.find(1) == uf.find(2)); // true
        System.out.println(uf.find(1) == uf.find(3)); // false
        int[][] edges = {{1, 1, 2}, {4, 1, 3}, {2, 2, 3}, {3, 3, 4}};
        System.out.println(kruskal(4, edges)); // 6
    }

    // 간선의 비용, 시작 정점, 끝 정점 순서로 비교합니다.
    // 정렬 기준: compare가 음수이면 first를 앞에 놓습니다.
    static class EdgeComparator implements Comparator<int[]> {
        @Override
        public int compare(int[] first, int[] second) {
            for (int i = 0; i < 3; i++) {
                if (first[i] != second[i]) {
                    return Integer.compare(first[i], second[i]);
                }
            }
            return 0;
        }
    }
}
