// 원본: python/백준/그래프/BFS/16234 인구 이동.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int lower = scanner.nextInt();
        int upper = scanner.nextInt();
        int[][] population = new int[n][n];
        for (int inputRow = 0; inputRow < population.length; inputRow++) {
            for (int inputCol = 0; inputCol < population[inputRow].length; inputCol++) {
                population[inputRow][inputCol] = scanner.nextInt();
            }
        }
        int days = 0;
        while (true) {
            boolean[][] visited = new boolean[n][n];
            int[][] nextPopulation = new int[n][];
            for (int i = 0; i < n; i++) {
                nextPopulation[i] = population[i].clone();
            }
            boolean moved = false;
            for (int sr = 0; sr < n; sr++) {
                for (int sc = 0; sc < n; sc++) {
                    if (!visited[sr][sc]) {
                        List<Integer> group = new ArrayList<>();
                        group.add(sr * n + sc);
                        visited[sr][sc] = true;
                        int total = 0;
                        for (int i = 0; i < group.size(); i++) {
                            int pos = group.get(i);
                            int r = pos / n;
                            int c = pos % n;
                            total += population[r][c];
                            for (int d = 0; d < 4; d++) {
                                int nr = r + dr[d];
                                int nc = c + dc[d];
                                if (nr < 0 || nr >= n || nc < 0 || nc >= n || visited[nr][nc]) {
                                    continue;
                                }
                                int difference = Math.abs(population[r][c] - population[nr][nc]);
                                if (difference >= lower && difference <= upper) {
                                    visited[nr][nc] = true;
                                    group.add(nr * n + nc);
                                }
                            }
                        }
                        if (group.size() > 1) {
                            moved = true;
                            int average = total / group.size();
                            for (int pos : group) {
                                nextPopulation[pos / n][pos % n] = average;
                            }
                        }
                    }
                }
            }
            if (!moved) {
                break;
            }
            population = nextPopulation;
            days++;
        }
        out.append(days);
        System.out.print(out);
    }

    static int[] dr = {1, -1, 0, 0};
    static int[] dc = {0, 0, 1, -1};
}
