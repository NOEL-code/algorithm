// 원본: python/백준/수학/10830 행렬 제곱.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
// 변환 참고: 빈 원본을 행렬의 이진 거듭제곱 풀이로 보완했습니다.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        long exponent = scanner.nextLong();
        int[][] base = new int[n][n];
        for (int inputRow = 0; inputRow < base.length; inputRow++) {
            for (int inputCol = 0; inputCol < base[inputRow].length; inputCol++) {
                base[inputRow][inputCol] = scanner.nextInt();
            }
        }
        int[][] result = new int[n][n];
        for (int i = 0; i < n; i++) {
            result[i][i] = 1;
            for (int j = 0; j < n; j++) {
                base[i][j] %= 1000;
            }
        }
        while (exponent > 0) {
            if ((exponent & 1) != 0) {
                result = multiply(result, base);
            }
            base = multiply(base, base);
            exponent >>= 1;
        }
        for (int[] row : result) {
            for (int value : row) {
                out.append(value).append(' ');
            }
            out.append('\n');
        }
        System.out.print(out);
    }

    static int[][] multiply(int[][] a, int[][] b) {
        int n = a.length;
        int[][] result = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int k = 0; k < n; k++) {
                for (int j = 0; j < n; j++) {
                    result[i][j] = (result[i][j] + a[i][k] * b[k][j]) % 1000;
                }
            }
        }
        return result;
    }
}
