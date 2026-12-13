// 원본: python/백준/정렬/24060 알고리즘 수업 - 병합 정렬1.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        target = scanner.nextInt();
        values = new int[n];
        for (int inputIndex = 0; inputIndex < values.length; inputIndex++) {
            values[inputIndex] = scanner.nextInt();
        }
        temp = new int[n];
        mergeSort(0, n - 1);
        out.append(answer);
        System.out.print(out);
    }

    static int[] values;
    static int[] temp;
    static int target;
    static int count;
    static int answer = -1;
    static void mergeSort(int left, int right) {
        if (left >= right) {
            return;
        }
        int mid = (left + right) / 2;
        mergeSort(left, mid);
        mergeSort(mid + 1, right);
        int i = left;
        int j = mid + 1;
        int k = left;
        while (i <= mid && j <= right) {
            if (values[i] <= values[j]) {
                temp[k] = values[i];
                k++;
                i++;
            } else {
                temp[k] = values[j];
                k++;
                j++;
            }
        }
        while (i <= mid) {
            temp[k] = values[i];
            k++;
            i++;
        }
        while (j <= right) {
            temp[k] = values[j];
            k++;
            j++;
        }
        for (k = left; k <= right; k++) {
            values[k] = temp[k];
            count++;
            if (count == target) {
                answer = values[k];
            }
        }
    }
}
