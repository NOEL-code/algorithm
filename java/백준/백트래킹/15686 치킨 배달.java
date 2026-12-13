// 원본: python/백준/백트래킹/15686 치킨 배달.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        keep = scanner.nextInt();
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                int value = scanner.nextInt();
                if (value == 1) {
                    homes.add(new int[] {r, c});
                } else if (value == 2) {
                    shops.add(new int[] {r, c});
                }
            }
        }
        selected = new int[keep];
        choose(0, 0);
        out.append(answer);
        System.out.print(out);
    }

    static List<int[]> homes = new ArrayList<>();
    static List<int[]> shops = new ArrayList<>();
    static int keep;
    static int answer = Integer.MAX_VALUE;
    static int[] selected;
    static void choose(int depth, int start) {
        if (depth == keep) {
            int sum = 0;
            for (int[] home : homes) {
                int best = Integer.MAX_VALUE;
                for (int index : selected) {
                    int[] shop = shops.get(index);
                    best =
                        Math.min(best, Math.abs(home[0] - shop[0]) + Math.abs(home[1] - shop[1]));
                }
                sum += best;
            }
            answer = Math.min(answer, sum);
            return;
        }
        for (int i = start; i <= shops.size() - (keep - depth); i++) {
            selected[depth] = i;
            choose(depth + 1, i + 1);
        }
    }
}
