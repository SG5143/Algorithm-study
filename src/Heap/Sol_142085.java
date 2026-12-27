package Heap;

import java.util.*;

/*
디펜스 게임
https://school.programmers.co.kr/learn/courses/30/lessons/142085
 */
public class Sol_142085 {

    public int solution(int n, int k, int[] enemy) {
        int round = 0;
        // 적수 관리하기 (내림차순)
        Queue<Integer> q = new PriorityQueue<>(Collections.reverseOrder());

        for(int curEnemy: enemy){
            q.add(curEnemy);
            n -= curEnemy;

            while(n < 0 && k > 0 && !q.isEmpty()){
                int chance = q.poll();
                n += chance;
                k--;
            }

            if(n < 0) break;

            round++;
        }

        return round;
    }

}
