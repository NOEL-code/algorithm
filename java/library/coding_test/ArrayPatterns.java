import java.util.Arrays;

/** 누적 합, 투 포인터, 슬라이딩 윈도우. 배열 인덱스는 0부터. */
public class ArrayPatterns {
    /** O(N) 전처리. [left, right) 구간 합 = prefix[right] - prefix[left]. */
    public static long[] prefixSum(int[] values) {
        long[] prefix = new long[values.length + 1];
        for (int i = 0; i < values.length; i++) {
            prefix[i + 1] = prefix[i] + values[i];
        }
        return prefix;
    }

    /** 오름차순 배열에서 합이 target인 서로 다른 두 위치, 없으면 null. O(N). */
    public static int[] findPair(int[] values, long target) {
        int left = 0;
        int right = values.length - 1;
        while (left < right) {
            long total = (long) values[left] + values[right];
            if (total == target) {
                return new int[] {left, right};
            }
            if (total < target) {
                left++;
            } else {
                right--;
            }
        }
        return null;
    }

    /**
     * 양수 배열에서 합이 target(양수) 이상인 최소 연속 구간 길이. O(N).
     * 답이 없으면 0. 음수가 있으면 구간 합의 단조성이 깨져 사용할 수 없다.
     */
    public static int minSubarrayLength(int[] values, long target) {
        int left = 0;
        int answer = values.length + 1;
        long total = 0;
        for (int right = 0; right < values.length; right++) {
            total += values[right];
            while (total >= target) {
                answer = Math.min(answer, right - left + 1);
                total -= values[left];
                left++;
            }
        }
        if (answer <= values.length) {
            return answer;
        } else {
            return 0;
        }
    }

    /** 길이가 정확히 k인 연속 구간의 최대 합. 1 <= k <= 배열 길이. O(N). */
    public static long maxWindowSum(int[] values, int k) {
        if (k < 1 || k > values.length) {
            throw new IllegalArgumentException("k는 1 이상 배열 길이 이하여야 합니다.");
        }
        long total = 0;
        for (int i = 0; i < k; i++) {
            total += values[i];
        }
        long answer = total; // 전부 음수일 수 있으므로 0으로 초기화하지 않는다.
        for (int right = k; right < values.length; right++) {
            total += (long) values[right] - values[right - k];
            answer = Math.max(answer, total);
        }
        return answer;
    }

    public static void main(String[] args) {
        long[] prefix = prefixSum(new int[] {3, 1, 4, 1, 5});
        System.out.println(prefix[4] - prefix[1]); // 6
        System.out.println(Arrays.toString(findPair(new int[] {1, 2, 4, 7, 11}, 9))); // [1, 3]
        System.out.println(minSubarrayLength(new int[] {2, 3, 1, 2, 4, 3}, 7)); // 2
        System.out.println(maxWindowSum(new int[] {-5, -2, -3, -1}, 2)); // -4
    }
}
