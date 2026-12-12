package DFS;

import java.util.*;

/*
힌트 스테이지
https://school.programmers.co.kr/learn/courses/30/lessons/468377
 */
public class Sol_468377 {

    private int minCost;
    private int[] tickets;
    private int[][] cost;
    private int[][] hint;

    public int solution(int[][] cost, int[][] hint) {
        this.minCost = Integer.MAX_VALUE;
        this.tickets = new int[cost.length];
        this.cost = cost;
        this.hint = hint;

        dfs(0, 0);

        return this.minCost;
    }

    private void dfs(int stage, int totalCost) {
        if (stage == this.cost.length) {
            this.minCost = Math.min(totalCost, this.minCost);
            return;
        }

        // 가지치기
        if (totalCost >= this.minCost) {
            return;
        }

        int count = Math.min(this.tickets[stage], this.cost.length - 1);
        totalCost += this.cost[stage][count];

        // 힌트 미구매
        dfs(stage + 1, totalCost);

        // 마지막일 경우 구매 패스
        if (stage == this.cost.length - 1) {
            return;
        }

        // 힌트 구매
        int[] save = this.tickets.clone();
        for (int i = 1; i < this.hint[stage].length; i++) {
            this.tickets[this.hint[stage][i] - 1]++;
        }

        dfs(stage + 1, totalCost + this.hint[stage][0]);

        // 복구
        this.tickets = save;
    }
}
