package 백준.자료구조.힙;

import java.io.*;
import java.util.*;

public class Boj_15591 {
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

    static class Edges{
        int to;
        int weight;

        Edges(int to, int weight){
            this.to = to;
            this.weight = weight;
        }
    }

    static int bfs(List<List<Edges>> graph, int k, int v){
        Queue<Integer> queue = new ArrayDeque<>();
        boolean[] visited = new boolean[graph.size()];

        int count = 0;

        queue.offer(v);
        visited[v] = true;

        while(!queue.isEmpty()){
            int current = queue.poll();

            for(Edges edge: graph.get(current)){
                if(!visited[edge.to] && edge.weight >= k) {
                    visited[edge.to] = true;
                    queue.offer(edge.to);
                    count++;
                }
            }
        }

        return count;
    }

    static void solve() throws Exception {
        int N = in.nextInt();
        int Q = in.nextInt();

        List<List<Edges>> graph = new ArrayList<>();

        for (int i = 0; i <= N; i++) {
            graph.add(new ArrayList<>());
        }

        for(int i = 0; i < N-1; i++){
            int p = in.nextInt();
            int q = in.nextInt();
            int r = in.nextInt();

            graph.get(p).add(new Edges(q, r));
            graph.get(q).add(new Edges(p, r));
        }

        for(int i = 0; i < Q; i++){
            int k = in.nextInt();
            int v = in.nextInt();
            int result = bfs(graph, k, v);
            println(result);
        }

    }
}
