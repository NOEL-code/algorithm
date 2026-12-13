// 원본: python/백준/다이나믹 프로그래밍/9465 스티커.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
// 변환 참고: 원본의 첫 스티커 인덱스와 n=1일 때의 범위 초과를 수정했습니다.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int tests = scanner.nextInt();
        for (int repeat1 = 0; repeat1 < tests; repeat1++) {
            int n = scanner.nextInt();
            int[][] stickers = new int[2][n];
            for (int inputRow = 0; inputRow < stickers.length; inputRow++) {
                for (int inputCol = 0; inputCol < stickers[inputRow].length; inputCol++) {
                    stickers[inputRow][inputCol] = scanner.nextInt();
                }
            }
            int none = 0;
            int top = 0;
            int bottom = 0;
            for (int col = 0; col < n; col++) {
                int nextNone = Math.max(none, Math.max(top, bottom));
                int nextTop = Math.max(none, bottom) + stickers[0][col];
                int nextBottom = Math.max(none, top) + stickers[1][col];
                none = nextNone;
                top = nextTop;
                bottom = nextBottom;
            }
            out.append(Math.max(none, Math.max(top, bottom))).append('\n');
        }
        System.out.print(out);
    }
}
