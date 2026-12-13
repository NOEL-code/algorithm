// 원본: python/백준/정렬/10814 나이순 정렬.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        String[][] people = new String[n][2];
        for (int i = 0; i < n; i++) {
            people[i][0] = scanner.next();
            people[i][1] = scanner.next();
        }
        // 객체 배열의 정렬은 안정 정렬이므로 나이가 같으면 입력 순서를 유지합니다.
        Arrays.sort(people, new AgeComparator());
        for (String[] person : people) {
            out.append(person[0]).append(' ').append(person[1]).append('\n');
        }
        System.out.print(out);
    }

    // 정렬 기준: compare가 음수이면 first를 앞에 놓습니다.
    static class AgeComparator implements Comparator<String[]> {
        @Override
        public int compare(String[] first, String[] second) {
            int firstAge = Integer.parseInt(first[0]);
            int secondAge = Integer.parseInt(second[0]);
            return Integer.compare(firstAge, secondAge);
        }
    }
}
