// 원본: python/백준/자료구조/덱, 큐/3190 뱀.py

package 백준.자료구조.덱_큐;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class Boj_3190 {
    static final Input in = new Input();
    static final StringBuilder out = new StringBuilder();
    static final int[] DR = {-1, 0, 1, 0}, DC = {0, 1, 0, -1};

    public static void main(String[] args) throws Exception {
        solve();
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));
        writer.write(out.toString());
        writer.flush();
    }

    static void println(Object value) {
        out.append(value).append('\n');
    }

    static class Input {
        final BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer tokens;

        String next() throws IOException {
            while (tokens == null || !tokens.hasMoreTokens()) {
                String line = reader.readLine();
                if (line == null) {
                    return null;
                }
                tokens = new StringTokenizer(line);
            }
            return tokens.nextToken();
        }

        int nextInt() throws IOException {
            return Integer.parseInt(next());
        }
    }

    static void solve() throws Exception {
        int n = in.nextInt(), k = in.nextInt();
        int[][] board = new int[n][n];
        while (k-- > 0) {
            board[in.nextInt() - 1][in.nextInt() - 1] = 1;
        }
        int l = in.nextInt();
        Map<Integer, String> turns = new HashMap<>();
        while (l-- > 0) {
            turns.put(in.nextInt(), in.next());
        }
        ArrayDeque<Integer> snake = new ArrayDeque<>();
        snake.add(0);
        board[0][0] = 2;
        int r = 0, c = 0, d = 1, time = 0;
        while (true) {
            time++;
            r += DR[d];
            c += DC[d];
            if (r < 0 || r >= n || c < 0 || c >= n || board[r][c] == 2) {
                break;
            }
            if (board[r][c] != 1) {
                int tail = snake.removeFirst();
                board[tail / n][tail % n] = 0;
            }
            board[r][c] = 2;
            snake.addLast(r * n + c);
            if (turns.containsKey(time)) {
                d = (d + (turns.get(time).equals("D") ? 1 : 3)) % 4;
            }
        }
        println(time);
    }
}
