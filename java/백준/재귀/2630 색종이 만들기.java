// 원본: python/백준/재귀/2630 색종이 만들기.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        paper = new int[n][n];
        for (int inputRow = 0; inputRow < paper.length; inputRow++) {
            for (int inputCol = 0; inputCol < paper[inputRow].length; inputCol++) {
                paper[inputRow][inputCol] = scanner.nextInt();
            }
        }
        divide(0, 0, n);
        out.append(counts[0]).append('\n').append(counts[1]);
        System.out.print(out);
    }

    static int[][] paper;
    static int[] counts = new int[2];
    static void divide(int row, int col, int size) {
        int color = paper[row][col];
        for (int r = row; r < row + size; r++) {
            for (int c = col; c < col + size; c++) {
                if (paper[r][c] != color) {
                    int half = size / 2;
                    divide(row, col, half);
                    divide(row, col + half, half);
                    divide(row + half, col, half);
                    divide(row + half, col + half, half);
                    return;
                }
            }
        }
        counts[color]++;
    }
}
