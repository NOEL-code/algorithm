// 원본: python/백준/정렬/17140 이차원 배열과 연산.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int targetRow = scanner.nextInt() - 1;
        int targetCol = scanner.nextInt() - 1;
        int target = scanner.nextInt();
        int[][] board = new int[100][100];
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                board[r][c] = scanner.nextInt();
            }
        }
        int rows = 3;
        int cols = 3;
        int answer = -1;
        for (int time = 0; time <= 100; time++) {
            if (board[targetRow][targetCol] == target) {
                answer = time;
                break;
            }
            if (time == 100) {
                break;
            }
            boolean rowOperation = rows >= cols;
            int[][] next = new int[100][100];
            int maxLength = 0;
            int lineCount;
            if (rowOperation) {
                lineCount = rows;
            } else {
                lineCount = cols;
            }
            for (int line = 0; line < (lineCount); line++) {
                int[] counts = new int[101];
                int lineLength;
                if (rowOperation) {
                    lineLength = cols;
                } else {
                    lineLength = rows;
                }
                for (int i = 0; i < (lineLength); i++) {
                    if (rowOperation) {
                        counts[board[line][i]]++;
                    } else {
                        counts[board[i][line]]++;
                    }
                }
                List<int[]> pairs = new ArrayList<>();
                for (int value = 1; value <= 100; value++) {
                    if (counts[value] > 0) {
                        pairs.add(new int[] {value, counts[value]});
                    }
                }
                pairs.sort(new PairComparator());
                int index = 0;
                for (int[] pair : pairs) {
                    if (index == 100) {
                        break;
                    }
                    if (rowOperation) {
                        next[line][index] = pair[0];
                        index++;
                        next[line][index] = pair[1];
                        index++;
                    } else {
                        next[index][line] = pair[0];
                        index++;
                        next[index][line] = pair[1];
                        index++;
                    }
                }
                maxLength = Math.max(maxLength, index);
            }
            board = next;
            if (rowOperation) {
                cols = maxLength;
            } else {
                rows = maxLength;
            }
        }
        out.append(answer);
        System.out.print(out);
    }

    // 정렬 기준: compare가 음수이면 first를 앞에 놓습니다.
    static class PairComparator implements Comparator<int[]> {
        @Override
        public int compare(int[] first, int[] second) {
            if (first[1] != second[1]) {
                return Integer.compare(first[1], second[1]);
            }
            return Integer.compare(first[0], second[0]);
        }
    }
}
