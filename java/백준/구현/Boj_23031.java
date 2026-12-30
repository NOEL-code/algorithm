package 백준.구현;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Boj_23031 {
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

    static class Zombie {
        int r;
        int c;
        int d = 2;

        Zombie(int r, int c){
            this.r = r;
            this.c = c;
        }
    }

    static void solve() throws Exception {
        int n = in.nextInt();
        String command = in.next();

        List<Zombie> zombies = new ArrayList<>();

        char[][] map = new char[n][];
        for (int r = 0; r < n; r++) {
            map[r] = in.next().toCharArray();

            for (int c = 0; c < n; c++){
                if (map[r][c] == 'Z'){
                    zombies.add(new Zombie(r, c));
                }
            }
        }

        boolean[][] light = new boolean[n][n];

        int currentR = 0;
        int currentC = 0;

        int[] DR = new int[]{0, -1, 0, 1};
        int[] DC = new int[]{1, 0, -1, 0};
        int d = 2;

        for (int i = 0; i < n; i++) {
            if (command.charAt(i) == 'F') {
                int nextR = currentR + DR[d];
                int nextC = currentC + DC[d];

                if (nextR >= 0 && nextR < n && nextC >= 0 && nextC < n) {
                    currentR = nextR;
                    currentC = nextC;
                }

            } else if (command.charAt(i) == 'L') {
                d = (d + 3) % 4;
            } else if (command.charAt(i) == 'R') {
                d = (d + 1) % 4;
            }
            
            if (map[currentR][currentC] == 'S') {
                for (int dr = -1; dr <= 1; dr++) {
                    for (int dc = -1; dc <= 1; dc++) {
                        int r = currentR + dr;
                        int c = currentC + dc;
                        if (r >= 0 && r < n && c >= 0 && c < n) {
                            light[r][c] = true;
                        }
                    }
                }
            } else if (map[currentR][currentC] == 'Z' && !light[currentR][currentC]) {
                println("Aaaaaah!");
                break;
            }


        }
        println("Phew...");
    }
}

