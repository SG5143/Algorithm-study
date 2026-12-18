package Array;

import java.util.*;

/*
시소 짝꿍
https://school.programmers.co.kr/learn/courses/30/lessons/152996
 */
public class Sol_152996 {
    public long solution(int[] weights) {
        long answer = 0;
        int[] count = new int[1001];

        // 몸무게 오름차순 정렬
        Arrays.sort(weights);

        for (int weight : weights) {
            // 현재 몸무게와 같은 기존 사람 수 만큼 추가
            answer += count[weight];

            // 현재 사람은 2m, 기존 사람은 4m
            if (weight % 2 == 0) {
                answer += count[weight / 2];
            }

            // 현재 사람은 2m, 기존 사람은 3m
            if (weight % 3 == 0) {
                answer += count[weight * 2 / 3];
            }

            // 현재 사람은 3m, 기존 사람은 4m
            if (weight % 4 == 0) {
                answer += count[weight * 3 / 4];
            }

            count[weight]++;
        }

        return answer;
    }
}
