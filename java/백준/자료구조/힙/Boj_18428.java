package 백준.자료구조.힙;

import java.io.*;
import java.util.StringTokenizer;

public class Boj_18428 {
    static final Input in = new Input();
    static final StringBuilder out = new StringBuilder();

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

    static final int[][] DIR = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
    };

    static boolean seesStudent(int i, int j) {
        for(int[] d : DIR){

            int r = i + d[0];
            int c = j + d[1];

            while (r < N && r >= 0 && c < N && c >= 0){
                if(map[r][c] == 'O'){
                    break;
                }
                if(map[r][c] == 'S'){
                    return true;
                }

                r = r + d[0];
                c = c + d[1];
            }
        }
        return false;
    }

    static boolean place(int start, int count){
        if(count == 3){
            for(int i = 0; i <  N; i++){
                for(int j = 0; j < N; j++){
                    if(map[i][j] == 'T' && seesStudent(i,j)){
                        return false;
                    }
                }
            }
            return true;
        }

        for(int idx = start; idx < N * N; idx++){
            int r = idx / N;
            int c = idx % N;

            if(map[r][c] != 'X'){
                continue;
            }

            map[r][c] = 'O';
            boolean success = place(idx+1, count+1);
            map[r][c] = 'X';

            if(success){
                return true;
            }
        }
        return false;
    }

    static int N;
    static char[][] map;

    static void solve() throws IOException {
        N = in.nextInt();
        map = new char[N][N];

        for(int i = 0; i < N; i++){
            for(int j = 0; j < N; j++){
                map[i][j] = in.next().charAt(0);
            }
        }
        println(place(0, 0) ? "YES" : "NO");
    }
}
