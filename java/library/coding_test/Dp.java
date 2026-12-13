import java.util.Arrays;

/** DP: 상태의 의미 → 점화식 → 초기값 → 계산 순서. */
public class Dp {
    /**
     * 양의 정수 동전을 무제한 사용해 target(0 이상)을 만드는 최소 개수.
     * dp[amount] = amount원을 만드는 최소 동전 개수. 불가능하면 -1.
     * O(동전 수 * target), 공간 O(target).
     */
    public static int minCoins(int[] coins, int target) {
        int[] dp = new int[target + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;
        for (int amount = 1; amount <= target; amount++) {
            for (int coin : coins) {
                // 불가능 상태에 1을 더하면 오버플로하므로 먼저 확인한다.
                if (coin <= amount && dp[amount - coin] != Integer.MAX_VALUE) {
                    dp[amount] = Math.min(dp[amount], dp[amount - coin] + 1);
                }
            }
        }
        if (dp[target] == Integer.MAX_VALUE) {
            return -1;
        } else {
            return dp[target];
        }
    }

    /**
     * 0/1 배낭: 각 물건은 최대 한 번 사용. items = {{양의 무게, 가치}, ...}.
     * dp[limit] = 무게 합이 limit 이하일 때 최대 가치. capacity >= 0.
     * O(N * capacity), 공간 O(capacity).
     */
    public static long knapsack(int[][] items, int capacity) {
        long[] dp = new long[capacity + 1];
        for (int[] item : items) {
            int weight = item[0];
            int value = item[1];
            // 역순 갱신해야 같은 물건을 이번 반복에서 재사용하지 않는다.
            for (int limit = capacity; limit >= weight; limit--) {
                dp[limit] = Math.max(dp[limit], dp[limit - weight] + value);
            }
        }
        return dp[capacity];
    }

    /**
     * 엄격하게 증가하는 최장 부분 수열 길이. O(N log N).
     * tails[i] = 길이 i+1인 증가 부분 수열의 마지막 값 중 최솟값.
     * tails 자체가 원본 배열의 실제 LIS인 것은 아니다.
     */
    public static int lisLength(int[] values) {
        int[] tails = new int[values.length];
        int size = 0;
        for (int value : values) {
            int left = 0;
            int right = size;
            while (left < right) { // 사용 중인 구간에서 lowerBound
                int mid = left + (right - left) / 2;
                if (tails[mid] < value) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }
            tails[left] = value;
            if (left == size) {
                size++;
            }
        }
        return size;
    }

    public static void main(String[] args) {
        System.out.println(minCoins(new int[] {1, 3, 4}, 6)); // 2: 3 + 3
        int[][] items = {{6, 13}, {4, 8}, {3, 6}, {5, 12}};
        System.out.println(knapsack(items, 7)); // 14
        System.out.println(lisLength(new int[] {10, 20, 10, 30, 20, 50})); // 4
    }
}
