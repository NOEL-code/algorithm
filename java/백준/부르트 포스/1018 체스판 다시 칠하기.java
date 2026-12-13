// 원본: python/백준/부르트 포스/1018 체스판 다시 칠하기.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        char[][] board = new char[n][];
        for (int i = 0; i < n; i++) {
            board[i] = scanner.next().toCharArray();
        }
        int answer = 64;
        for (int r = 0; r + 8 <= n; r++) {
            for (int c = 0; c + 8 <= m; c++) {
                int mismatch = 0;
                for (int i = r; i < r + 8; i++) {
                    for (int j = c; j < c + 8; j++) {
                        char expectedColor;
                        if ((i + j) % 2 == 0) {
                            expectedColor = 'W';
                        } else {
                            expectedColor = 'B';
                        }
                        if (board[i][j] != (expectedColor)) {
                            mismatch++;
                        }
                    }
                }
                answer = Math.min(answer, Math.min(mismatch, 64 - mismatch));
            }
        }
        out.append(answer);
        System.out.print(out);
    }
}
