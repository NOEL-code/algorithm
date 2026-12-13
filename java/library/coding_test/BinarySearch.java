
/** 정렬된 배열의 이진 탐색과 답을 찾는 매개 변수 탐색. */
public class BinarySearch {
    /** 오름차순 정렬 필수. 일치하는 인덱스 하나, 없으면 -1. O(log N). */
    public static int binarySearch(int[] values, int target) {
        int left = 0;
        int right = values.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (values[mid] == target) {
                return mid;
            }
            if (values[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    /** target 이상인 첫 위치. 모두 작으면 배열 길이. O(log N). */
    public static int lowerBound(int[] values, int target) {
        int left = 0;
        int right = values.length; // [left, right)
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (values[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    /** Python bisect_right: target 초과인 첫 위치. O(log N). */
    public static int upperBound(int[] values, int target) {
        int left = 0;
        int right = values.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (values[mid] <= target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    /**
     * 0 이상인 정수 구간 [left, right]에서 제곱이 target 이상인 첫 값을 찾는다.
     * 답이 없으면 최초 right + 1. int 최대값 + 1도 표현하도록 long을 반환한다.
     * 조건식은 반복문 안에 직접 작성한다. O(log(범위 크기)).
     */
    public static long firstSquareAtLeast(int left, int right, long target) {
        long low = left;
        long high = right;
        long answer = high + 1;
        while (low <= high) {
            long mid = low + (high - low) / 2;
            if (mid * mid >= target) {
                answer = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return answer;
    }

    /**
     * 양의 정수 길이 cables로 required(양수)개 이상 만드는 최대 길이.
     * 불가능하거나 빈 배열이면 0. O(N log(max(cables))).
     */
    public static int maxCableLength(int[] cables, long required) {
        long left = 1;
        long right = 0;
        long answer = 0; // 0으로 나누지 않게 1부터
        for (int cable : cables) {
            right = Math.max(right, cable);
        }
        while (left <= right) {
            long mid = left + (right - left) / 2;
            long count = 0; // 조각 수의 합은 int 범위를 넘을 수 있다.
            for (int cable : cables) {
                count += cable / mid;
            }
            if (count >= required) {
                answer = mid;
                left = mid + 1; // 가능한 값 중 더 큰 답
            } else {
                right = mid - 1;
            }
        }
        return (int) answer;
    }

    public static void main(String[] args) {
        int[] values = {1, 2, 2, 2, 5, 8};
        System.out.println(binarySearch(values, 5)); // 4
        System.out.println(lowerBound(values, 2)); // 1
        System.out.println(lowerBound(values, 2) + " " + upperBound(values, 2)); // 1 4
        System.out.println(upperBound(values, 2) - lowerBound(values, 2)); // 3
        System.out.println(firstSquareAtLeast(0, 100, 30)); // 6
        System.out.println(maxCableLength(new int[] {802, 743, 457, 539}, 11)); // 200
    }
}
