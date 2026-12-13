import java.util.ArrayList;
import java.util.List;

/** 백트래킹: 선택 → 재귀 → 원상복구. */
public class Backtracking {
    /**
     * 1~n에서 중복 없이 length개를 순서 있게 선택. 0 <= length <= n.
     * 결과 복사 포함 O(length * n! / (n-length)!) 규모이므로 작은 입력용.
     */
    public static List<List<Integer>> permutations(int n, int length) {
        List<List<Integer>> result = new ArrayList<>();
        permute(n, length, new boolean[n + 1], new ArrayList<>(), result);
        return result;
    }

    private static void permute(
        int n, int length, boolean[] used, List<Integer> path, List<List<Integer>> result) {
        if (path.size() == length) {
            result.add(new ArrayList<>(path)); // 복사해야 같은 리스트를 공유하지 않는다.
            return;
        }
        for (int value = 1; value <= n; value++) {
            if (used[value]) {
                continue;
            }
            used[value] = true;
            path.add(value);
            permute(n, length, used, path, result);
            path.remove(path.size() - 1);
            used[value] = false; // 다른 경로에서 다시 선택하도록 복구
        }
    }

    /** 1~n에서 length개를 순서 없이 선택. 0 <= length <= n. */
    public static List<List<Integer>> combinations(int n, int length) {
        List<List<Integer>> result = new ArrayList<>();
        combine(n, length, 1, new ArrayList<>(), result);
        return result;
    }

    private static void combine(
        int n, int length, int start, List<Integer> path, List<List<Integer>> result) {
        if (path.size() == length) {
            result.add(new ArrayList<>(path));
            return;
        }
        int needed = length - path.size();
        // 남은 수로 length개를 채울 수 없는 가지는 탐색하지 않는다.
        for (int value = start; value <= n - needed + 1; value++) {
            path.add(value);
            combine(n, length, value + 1, path, result);
            path.remove(path.size() - 1);
        }
    }

    public static void main(String[] args) {
        System.out.println(permutations(3, 2)); // [[1, 2], [1, 3], [2, 1], [2, 3], [3, 1], [3, 2]]
        System.out.println(combinations(3, 2)); // [[1, 2], [1, 3], [2, 3]]
        // 후보가 많으면 전부 저장하는 대신 답 갱신/출력을 고려한다.
    }
}
