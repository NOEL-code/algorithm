// 원본: python/백준/그래프/DFS/3182 한동이는 공부가 하기 싫어.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] next = new int[n + 1];
        int[] visited = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            next[i] = scanner.nextInt();
        }
        int best = 0;
        int answer = 1;
        for (int start = 1; start <= n; start++) {
            int node = start;
            int count = 0;
            while (visited[node] != start) {
                visited[node] = start;
                count++;
                node = next[node];
            }
            if (count > best) {
                best = count;
                answer = start;
            }
        }
        out.append(answer);
        System.out.print(out);
    }
}
