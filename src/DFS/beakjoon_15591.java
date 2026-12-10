package DFS;

import java.util.*;

public class beakjoon_15591 {

    // https://acmicpc.net/problem/15591
    // MooTube (Silver)

    static HashMap<Integer, Map<Integer, Integer>> map = new HashMap<>();
    static boolean[] visited;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int q = sc.nextInt();

        int[][] list = new int[q][2];

        for (int i = 0; i < n - 1; i++) {
            int vp = sc.nextInt();
            int vq = sc.nextInt();
            int vr = sc.nextInt();

            map.putIfAbsent(vp, new HashMap<>());
            map.putIfAbsent(vq, new HashMap<>());

            map.get(vp).put(vq, vr);
            map.get(vq).put(vp, vr);
        }

        for (int i = 0; i < q; i++) {
            int vk = sc.nextInt();
            int vv = sc.nextInt();

            int[] temp = new int[]{vk, vv};
            list[i] = temp;
        }


        for (int i = 0; i < q; i++) {
            int startNode = list[i][1];
            int usado = list[i][0];

            visited = new boolean[n + 1];

            dfs(startNode, usado);

            int count = 0;

            for (boolean value : visited) {
                if (value) {
                    count++;
                }
            }

            System.out.println(count - 1);
        }

    }

    private static void dfs(int startNode, int usado) {
        if (visited[startNode]) {
            return;
        }

        visited[startNode] = true;

        Map<Integer, Integer> map1 = map.get(startNode);

        for (int key : map1.keySet()) {
            if (!visited[key] && map1.get(key) >= usado) {
                dfs(key, usado);
            }
        }

    }
}
