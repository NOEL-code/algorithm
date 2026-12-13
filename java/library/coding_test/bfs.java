// 원본: python/library/coding_test/bfs.py

package library.coding_test;

import java.io.*;
import java.util.*;

class CodingTest_bfs {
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
                if (line == null) return null;
                tokens = new StringTokenizer(line);
            }
            return tokens.nextToken();
        }

        int nextInt() throws IOException {
            return Integer.parseInt(next());
        }

        long nextLong() throws IOException {
            return Long.parseLong(next());
        }

        String line() throws IOException {
            tokens = null;
            return reader.readLine();
        }
    }

    static void solve() throws Exception {
        int[][] g = {{}, {2, 3}, {1, 4}, {1}, {2}, {}};
        int[] d = bfs(g, 1);
        println(Arrays.toString(Arrays.copyOfRange(d, 1, d.length)));
        println(gridBfs(new int[][] {{1, 0, 1}, {1, 1, 1}, {0, 0, 1}}, 0, 0, 2, 2));
    }

    // 시작점 거리는 0, 도달 불가능한 정점은 -1. O(V+E).
    static int[] bfs(int[][] g, int start) {
        int[] d = new int[g.length];
        Arrays.fill(d, -1);
        d[start] = 0;
        ArrayDeque<Integer> q = new ArrayDeque<>();
        q.add(start);
        while (!q.isEmpty()) {
            int u = q.remove();
            for (int v : g[u])
                if (d[v] < 0) {
                    d[v] = d[u] + 1;
                    q.add(v);
                }
        }
        return d;
    }

    // 1=통로, 0=벽. 시작 칸을 제외한 이동 횟수. board는 수정하지 않습니다.
    static int gridBfs(int[][] board, int sr, int sc, int er, int ec) {
        int n = board.length, m = board[0].length;
        if (board[sr][sc] == 0 || board[er][ec] == 0) return -1;
        int[][] d = new int[n][m];
        for (int[] row : d) Arrays.fill(row, -1);
        d[sr][sc] = 0;
        ArrayDeque<Integer> q = new ArrayDeque<>();
        q.add(sr * m + sc);
        while (!q.isEmpty()) {
            int u = q.remove(), r = u / m, c = u % m;
            if (r == er && c == ec) return d[r][c];
            for (int k = 0; k < 4; k++) {
                int nr = r + DR[k], nc = c + DC[k];
                if (nr >= 0 && nr < n && nc >= 0 && nc < m && board[nr][nc] == 1 && d[nr][nc] < 0) {
                    d[nr][nc] = d[r][c] + 1;
                    q.add(nr * m + nc);
                }
            }
        }
        return -1;
    }
}
