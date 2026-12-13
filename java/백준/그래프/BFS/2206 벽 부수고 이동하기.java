// 원본: python/백준/그래프/BFS/2206 벽 부수고 이동하기.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
// 변환 참고: 원본의 방문 배열 차원, 큐 초기화, 들여쓰기와 다음 좌표 저장 오류를 수정했습니다.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        char[][] board = new char[n][];
        for (int r = 0; r < n; r++) {
            board[r] = scanner.next().toCharArray();
        }
        // (칸 번호 * 2 + 벽 파괴 여부)로 상태를 표현해 객체 생성을 줄입니다.
        int[] distance = new int[n * m * 2];
        int[] queue = new int[n * m * 2];
        int head = 0;
        int tail = 0;
        int answer = -1;
        queue[tail] = 0;
        tail++;
        distance[0] = 1;
        while (head < tail) {
            int state = queue[head];
            head++;
            int pos = state / 2;
            int broken = state % 2;
            int r = pos / m;
            int c = pos % m;
            if (r == n - 1 && c == m - 1) {
                answer = distance[state];
                break;
            }
            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d];
                int nc = c + dc[d];
                if (nr < 0 || nr >= n || nc < 0 || nc >= m) {
                    continue;
                }
                int nextBroken = broken + (board[nr][nc] - '0');
                if (nextBroken > 1) {
                    continue;
                }
                int next = (nr * m + nc) * 2 + nextBroken;
                if (distance[next] == 0) {
                    distance[next] = distance[state] + 1;
                    queue[tail] = next;
                    tail++;
                }
            }
        }
        out.append(answer);
        System.out.print(out);
    }

    static int[] dr = {1, -1, 0, 0};
    static int[] dc = {0, 0, 1, -1};
}
