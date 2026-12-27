package Tree;

import java.util.*;

/*
실패이유
1. 처음에 앞뒤를 비교하고 큐 크기를 과하게 늘리지 않으려 사용했지만, 트리셋은 중복을 허용하지 않음

2. 찬스로 방어하는 과정에서 (이전 라운드의 큰 적 수를 현재 적 수에서 빼면서)
남은 적 수가 음수가 되어 오히려 병사가 추가되는 상황 발생
 */

public class Sol_142085_fail {

    public int solution(int n, int k, int[] enemy) {
        int round = 0;

        // 무적권 개수 만큰 적수 담을 자료구조 -> 오름차순
        TreeSet<Integer> set = new TreeSet<>();

        boolean isGameOver = false;
        while (!isGameOver && (round < enemy.length)) {
            int curEnemy = enemy[round];

            set.add(curEnemy);

//             if(k > 0){
//                 if(set.size() < k){
//                     set.add(curEnemy);
//                 }else if(set.first() < curEnemy){
//                     set.pollFirst();
//                     set.add(curEnemy);
//                 }
//             }

            while (n < curEnemy && k > 0 && !set.isEmpty()) {
                int chance = set.pollLast();
                k--;
                curEnemy -= chance;
            }

            // 남은 병사의 수보다 현재 라운드의 적의 수가 더 많으면 게임이 종료
            if (n < curEnemy) {
                isGameOver = true;
            } else {
                n -= curEnemy;
                round++;
            }
        }

        return round;
    }

}
