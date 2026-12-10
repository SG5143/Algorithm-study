package DFS;

import java.util.*;

/*
2025 카카오 하반기 1차 > 바이러스 파이프
https://school.programmers.co.kr/learn/courses/30/lessons/468373
 */
class Sol_468373 {

    private List<List<Edge>> graph;
    private int maxDepth;
    private int max;

    private static class Edge{
        int to;
        int type;

        Edge(int to, int type) {
            this.to = to;
            this.type = type;
        }
    }

    public int solution(int n, int infection, int[][] edges, int k) {
        this.graph = new ArrayList<>();
        this.maxDepth = k;
        this.max = 0;

        for(int i = 0; i <= n ; i++){
            this.graph.add(new ArrayList<>());
        }

        for(int[] edge: edges){
            int from = edge[0];
            int to = edge[1];
            int type = edge[2];

            this.graph.get(from).add(new Edge(to, type));
            this.graph.get(to).add(new Edge(from, type));
        }

        boolean[] infected = new boolean[n+1];
        infected[infection] = true;

        dfs(0, infected);

        return max;
    }

    private void dfs(int depth, boolean[] infected){
        int count = 0;

        for(boolean isInfected: infected){
            if(isInfected) count++;
        }

        this.max = Math.max(max, count);

        if(depth == this.maxDepth){
            return;
        }

        for(int i = 1; i <= 3; i++){
            boolean[] infectedResult = spread(i, infected);

            if(Arrays.equals(infected, infectedResult)){
                continue;
            }

            dfs(depth + 1, infectedResult);
        }
    }

    private boolean[] spread(int type, boolean[] infected){
        boolean[] clone = infected.clone();

        Queue<Integer> queue = new ArrayDeque<>();
        for(int i = 1; i < clone.length; i++){
            if(clone[i]){
                queue.offer(i);
            }
        }

        while(!queue.isEmpty()){
            int current = queue.poll();

            for(Edge edge: this.graph.get(current)){
                if(edge.type != type) {
                    continue;
                }

                if(clone[edge.to] == true){
                    continue;
                }

                clone[edge.to] = true;
                queue.offer(edge.to);
            }
        }

        return clone;
    }

}