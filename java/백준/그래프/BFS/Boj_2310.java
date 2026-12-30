package 백준.그래프.BFS;

import java.io.*;
import java.lang.reflect.Array;
import java.util.*;

public class Boj_2310 {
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

    static boolean bfs(char[] roomTypes, int[] costs, List<List<Integer>> graph){

        int n = roomTypes.length -1;

        int startMoney = 0;

        if (roomTypes[1] == 'L'){
            startMoney += costs[1];
        } else if (roomTypes[1] == 'T') {
            if (startMoney < costs[1]){
                return false;
            }
            startMoney -= costs[1];
        }

        int[] bestMoney = new int[n + 1];

        Arrays.fill(bestMoney, -1);

        bestMoney[1] = startMoney;

        Queue<int []> queue = new ArrayDeque<>();

        queue.offer(new int[]{1, startMoney});

        while (!queue.isEmpty()){
            int[] state = queue.poll();
            int currentRoom = state[0];
            int money = state[1];

            if (currentRoom == n){
                return true;
            }

            for( int nextRoom : graph.get(currentRoom)){
                int nextMoney = money;

                if (roomTypes[nextRoom] == 'L'){
                    nextMoney = Math.max(nextMoney, costs[nextRoom]);
                } else if (roomTypes[nextRoom] == 'T') {
                    if (nextMoney < costs[nextRoom]){
                        continue;
                    }
                    nextMoney -= costs[nextRoom];
                }

                if (nextMoney > bestMoney[nextRoom]){
                    bestMoney[nextRoom] = nextMoney;
                    queue.offer(new int[] {nextRoom, nextMoney});
                }
            }
        }

        return false;
    }
    static void solve() throws Exception {
        int n = in.nextInt();

        while (n != 0){
            char[] roomTypes = new char[n+1];
            int[] costs = new int[n+1];
            List<List<Integer>> graph = new ArrayList<>();

            for (int i = 0; i <= n; i++) {
                graph.add(new ArrayList<>());
            }

            for (int room = 1; room <= n; room++){
                roomTypes[room] = in.next().charAt(0);
                costs[room] = in.nextInt();

                int nextRoom = in.nextInt();

                while (nextRoom != 0){
                    graph.get(room).add(nextRoom);
                    nextRoom = in.nextInt();

                }
            }

            println(bfs(roomTypes, costs, graph) ? "Yes" : "No");
            n = in.nextInt();
        }
    }

}
