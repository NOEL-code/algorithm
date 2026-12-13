// 원본: python/백준/재귀/2448 별 찍기 - 11.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
// 변환 참고: 원본의 사각형 별 패턴을 파일명의 2448번 삼각형 별 패턴으로 수정했습니다.
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        stars = new char[n][2 * n - 1];
        for (char[] row : stars) {
            Arrays.fill(row, ' ');
        }
        draw(0, n - 1, n);
        for (char[] row : stars) {
            out.append(row).append('\n');
        }
        System.out.print(out);
    }

    static char[][] stars;
    static void draw(int row, int col, int height) {
        if (height == 3) {
            stars[row][col] = '*';
            stars[row + 1][col - 1] = '*';
            stars[row + 1][col + 1] = '*';
            for (int i = -2; i <= 2; i++) {
                stars[row + 2][col + i] = '*';
            }
            return;
        }
        int half = height / 2;
        draw(row, col, half);
        draw(row + half, col - half, half);
        draw(row + half, col + half, half);
    }
}
