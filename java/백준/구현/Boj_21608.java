// 원본: python/백준/구현/21608 상어 초등학교.py

package 백준.구현;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Boj_21608 {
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
        int n = in.nextInt(), count = n * n;
        int[] order = new int[count];
        int[][] likes = new int[count + 1][4];
        for (int i = 0; i < count; i++) {
            int s = in.nextInt();
            order[i] = s;
            for (int j = 0; j < 4; j++) {
                likes[s][j] = in.nextInt();
            }
        }
        int[][] seat = new int[n][n];
        for (int s : order) {
            int bestLike = -1, bestEmpty = -1, br = 0, bc = 0;
            for (int r = 0; r < n; r++) {
                for (int c = 0; c < n; c++) {
                    if (seat[r][c] == 0) {
                        int like = 0, empty = 0;
                        for (int k = 0; k < 4; k++) {
                            int nr = r + DR[k], nc = c + DC[k];
                            if (nr >= 0 && nr < n && nc >= 0 && nc < n) {
                                if (seat[nr][nc] == 0) {
                                    empty++;
                                } else if (isFavorite(likes[s], seat[nr][nc])) {
                                    like++;
                                }
                            }
                        }
                        if (like > bestLike || like == bestLike && empty > bestEmpty) {
                            bestLike = like;
                            bestEmpty = empty;
                            br = r;
                            bc = c;
                        }
                    }
                }
            }
            seat[br][bc] = s;
        }
        int ans = 0;
        int[] score = {0, 1, 10, 100, 1000};
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                int like = 0;
                for (int k = 0; k < 4; k++) {
                    int nr = r + DR[k], nc = c + DC[k];
                    if (nr >= 0 && nr < n && nc >= 0 && nc < n
                        && isFavorite(likes[seat[r][c]], seat[nr][nc])) {
                        like++;
                    }
                }
                ans += score[like];
            }
        }
        println(ans);
    }

    static boolean isFavorite(int[] favorites, int student) {
        for (int favorite : favorites) {
            if (favorite == student) {
                return true;
            }
        }
        return false;
    }
}
