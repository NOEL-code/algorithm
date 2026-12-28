package 백준.구현;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;

public class Boj_4673 {
    public static void main(String[] args) throws IOException {
        int limit = 10_000;
        boolean[] generated = new boolean[limit + 1];

        for (int number = 1; number <= limit; number++) {
            int sum = number;
            for (int digits = number; digits > 0; digits /= 10) {
                sum += digits % 10;
            }
            if (sum <= limit) {
                generated[sum] = true;
            }
        }

        StringBuilder out = new StringBuilder();
        for (int number = 1; number <= limit; number++) {
            if (!generated[number]) {
                out.append(number).append('\n');
            }
        }

        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));
        writer.write(out.toString());
        writer.flush();
    }
}
