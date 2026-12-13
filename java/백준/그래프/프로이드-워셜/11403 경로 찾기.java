// 원본: python/백준/그래프/프로이드-워셜/11403 경로 찾기.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[][] reachable = new int[n][n];
        for (int inputRow = 0; inputRow < reachable.length; inputRow++) {
            for (int inputCol = 0; inputCol < reachable[inputRow].length; inputCol++) {
                reachable[inputRow][inputCol] = scanner.nextInt();
            }
        }
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (reachable[i][k] == 1 && reachable[k][j] == 1) {
                        reachable[i][j] = 1;
                    }
                }
            }
        }
        for (int[] row : reachable) {
            for (int value : row) {
                out.append(value).append(' ');
            }
            out.append('\n');
        }
        System.out.print(out);
    }
}
