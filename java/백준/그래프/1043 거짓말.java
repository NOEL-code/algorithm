// 원본: python/백준/그래프/1043 거짓말.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
// 변환 참고: 미완성 원본에 진실을 아는 사람과 파티 참여자를 연결하는 Union-Find 풀이를
// 구현했습니다.
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        DSU dsu = new DSU(n + 1);
        int truthCount = scanner.nextInt();
        for (int i = 0; i < truthCount; i++) {
            dsu.union(0, scanner.nextInt());
        }
        List<int[]> parties = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            int inputLength1 = scanner.nextInt();
            int[] party = new int[inputLength1];
            for (int inputIndex = 0; inputIndex < party.length; inputIndex++) {
                party[inputIndex] = scanner.nextInt();
            }
            parties.add(party);
            for (int j = 1; j < party.length; j++) {
                dsu.union(party[0], party[j]);
            }
        }
        int answer = 0;
        for (int[] party : parties) {
            if (party.length == 0 || dsu.find(party[0]) != dsu.find(0)) {
                answer++;
            }
        }
        out.append(answer);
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
