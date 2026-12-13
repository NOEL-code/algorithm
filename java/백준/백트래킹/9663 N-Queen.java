// 원본: python/백준/백트래킹/9663 N-Queen.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    static int n;
    static int count = 0;
    static boolean[] usedColumns;
    static boolean[] usedDiagonal1;
    static boolean[] usedDiagonal2;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        n = scanner.nextInt();
        usedColumns = new boolean[n];
        usedDiagonal1 = new boolean[2 * n];
        usedDiagonal2 = new boolean[2 * n];
        placeQueen(0);
        System.out.println(count);
    }

    static void placeQueen(int row) {
        if (row == n) {
            count++;
            return;
        }

        for (int col = 0; col < n; col++) {
            // 같은 대각선에 있는 칸은 row + col 또는 row - col 값이 같습니다.
            // 배열 인덱스가 음수가 되지 않도록 두 번째 값에는 n을 더합니다.
            int diagonal1 = row + col;
            int diagonal2 = row - col + n;
            if (usedColumns[col] || usedDiagonal1[diagonal1] || usedDiagonal2[diagonal2]) {
                continue;
            }

            usedColumns[col] = true;
            usedDiagonal1[diagonal1] = true;
            usedDiagonal2[diagonal2] = true;
            placeQueen(row + 1);

            // 다른 위치도 시도할 수 있도록 놓았던 퀸을 치웁니다.
            usedColumns[col] = false;
            usedDiagonal1[diagonal1] = false;
            usedDiagonal2[diagonal2] = false;
        }
    }
}
