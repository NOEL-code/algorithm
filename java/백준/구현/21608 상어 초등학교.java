// 원본: python/백준/구현/21608 상어 초등학교.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[][] likes = new int[n * n + 1][4];
        int[][] seats = new int[n][n];
        int[] order = new int[n * n];
        for (int i = 0; i < order.length; i++) {
            order[i] = scanner.nextInt();
            likes[order[i]] = new int[4];
            for (int inputIndex = 0; inputIndex < likes[order[i]].length; inputIndex++) {
                likes[order[i]][inputIndex] = scanner.nextInt();
            }
        }
        for (int student : order) {
            int bestRow = 0;
            int bestCol = 0;
            int bestLikes = -1;
            int bestEmpty = -1;
            for (int r = 0; r < n; r++) {
                for (int c = 0; c < n; c++) {
                    if (seats[r][c] == 0) {
                        int friends = 0;
                        int empty = 0;
                        for (int d = 0; d < 4; d++) {
                            int nr = r + dr[d];
                            int nc = c + dc[d];
                            if (nr < 0 || nr >= n || nc < 0 || nc >= n) {
                                continue;
                            }
                            if (seats[nr][nc] == 0) {
                                empty++;
                            } else if (likes(likes[student], seats[nr][nc])) {
                                friends++;
                            }
                        }
                        if (friends > bestLikes || (friends == bestLikes && empty > bestEmpty)) {
                            bestLikes = friends;
                            bestEmpty = empty;
                            bestRow = r;
                            bestCol = c;
                        }
                    }
                }
            }
            seats[bestRow][bestCol] = student;
        }
        int[] score = {0, 1, 10, 100, 1000};
        int answer = 0;
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                int friends = 0;
                for (int d = 0; d < 4; d++) {
                    int nr = r + dr[d];
                    int nc = c + dc[d];
                    if (nr >= 0 && nr < n && nc >= 0 && nc < n
                        && likes(likes[seats[r][c]], seats[nr][nc])) {
                        friends++;
                    }
                }
                answer += score[friends];
            }
        }
        out.append(answer);
        System.out.print(out);
    }

    static int[] dr = {1, -1, 0, 0};
    static int[] dc = {0, 0, 1, -1};
    static boolean likes(int[] favorites, int student) {
        for (int favorite : favorites) {
            if (favorite == student) {
                return true;
            }
        }
        return false;
    }
}
