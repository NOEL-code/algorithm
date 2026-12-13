package 구현;

import java.io.*;
import java.util.*;

public class SelfNumber_4673 {
    static void main(String[] args) {
        boolean[] generated = new boolean[10001];

        for(int i = 0; i < 10000; i++){
            int number = i;
            int sum = i;

            while(number > 0){
                sum += number % 10;
                number /= 10;
            }

            if (sum <= 10000) {
                generated[sum] = true;
            }
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 1; i <= 10000; i++){
            if (!generated[i]){
                sb.append(i).append('\n');
            }
        }
    }
}
