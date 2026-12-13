// 원본: python/백준/자료구조/덱, 큐/대관람차.py
// 각 파일을 Main.java로 복사하여 단독 컴파일하거나 run.sh로 실행하세요.
// 변환 참고: 문제 번호와 입력 규격이 없는 연습 코드입니다. 원본의 고정 데이터 [2, 3, 1, 5]를
// 유지했습니다.
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        StringBuilder out = new StringBuilder();
        int capacity = 4;
        Deque<Integer> waiting = new ArrayDeque<>(Arrays.asList(3, 1, 5));
        List<Integer> wheel = new ArrayList<>(Arrays.asList(2, 0, 0, 0));
        int elapsed = 0;
        while (!wheel.isEmpty()) {
            elapsed++;
            for (int i = 0; i < wheel.size(); i++) {
                wheel.set(i, wheel.get(i) - 1);
            }
            if (wheel.get(0) <= 0) {
                wheel.remove(0);
            }
            if (!waiting.isEmpty() && wheel.size() < capacity) {
                wheel.add(waiting.removeFirst());
            }
            if (!wheel.isEmpty()) {
                wheel.add(wheel.remove(0));
            }
        }
        out.append(elapsed);
        System.out.print(out);
    }
}
