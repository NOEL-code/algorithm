package 백준.그래프.프로이드_워셜;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Boj_10159 {
    static final Input in = new Input();
    static final StringBuilder out = new StringBuilder();
    static final long INF = Long.MAX_VALUE / 4;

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
        int N = in.nextInt();
        int M = in.nextInt();

        boolean [][] heavierThan = new boolean[N + 1][N + 1];


        for (int i = 0; i < M; i++){
            int heavier = in.nextInt();
            int lighter = in.nextInt();

            heavierThan[heavier][lighter] = true;
        }


        for (int k = 0; k < N + 1; k++){
            for (int i = 0; i < N + 1; i++){
                for (int j = 0; j < N + 1; j++){
                    if (heavierThan[i][k] && heavierThan[k ][j]){
                        heavierThan[i][j] = true;
                    }
                }
            }
        }

        for (int i = 1; i <= N; i++){
            int count = 0;
            for (int j = 1; j <= N; j++){
                if (i != j && !heavierThan[i][j] && !heavierThan[j][i]){
                    count++;
                }
            }

            println(count);
        }
    }
}
