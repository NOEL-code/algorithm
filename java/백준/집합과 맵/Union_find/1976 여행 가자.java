// 원본: python/백준/집합과 맵/Union_find/1976 여행 가자.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
// 변환 참고: 원본의 입력 형식과 find 반환 오류를 수정했습니다. 인접 행렬과 길이 M의 여행 경로를
// 읽습니다.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        DSU dsu = new DSU(n + 1);
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (scanner.nextInt() == 1) {
                    dsu.union(i, j);
                }
            }
        }
        int root = dsu.find(scanner.nextInt());
        boolean possible = true;
        for (int i = 1; i < m; i++) {
            if (dsu.find(scanner.nextInt()) != root) {
                possible = false;
            }
        }
        if (possible) {
            out.append("YES");
        } else {
            out.append("NO");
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
