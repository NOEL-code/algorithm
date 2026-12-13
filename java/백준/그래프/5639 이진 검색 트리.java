// 원본: python/백준/그래프/5639 이진 검색 트리.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        List<Integer> preorder = new ArrayList<>();
        while (scanner.hasNextInt()) {
            int value = scanner.nextInt();
            preorder.add(value);
        }
        int n = preorder.size();
        int[] nextGreater = new int[n];
        int[] monotonic = new int[n];
        Arrays.fill(nextGreater, n);
        int size = 0;
        for (int i = 0; i < n; i++) {
            while (size > 0 && preorder.get(monotonic[size - 1]) < preorder.get(i)) {
                size--;
                nextGreater[monotonic[size]] = i;
            }
            monotonic[size] = i;
            size++;
        }
        // 명시적 스택으로 편향 트리에서도 재귀 스택 초과를 피합니다.
        Deque<int[]> stack = new ArrayDeque<>();
        if (n > 0) {
            stack.push(new int[] {0, n - 1, 0});
        }
        while (!stack.isEmpty()) {
            int[] frame = stack.pop();
            int left = frame[0];
            int right = frame[1];
            if (left > right) {
                continue;
            }
            if (frame[2] == 1) {
                out.append(preorder.get(left)).append('\n');
                continue;
            }
            int split = Math.min(nextGreater[left], right + 1);
            stack.push(new int[] {left, right, 1});
            stack.push(new int[] {split, right, 0});
            stack.push(new int[] {left + 1, split - 1, 0});
        }
        System.out.print(out);
    }
}
