package DP;

import java.util.*;

/*
배달
https://school.programmers.co.kr/learn/courses/30/lessons/12978
 */
public class Sol_12978 {
    public int solution(int N, int[][] road, int K) {
        int answer = 0;
        int[][] dist = new int[N + 1][N + 1];

        // 거리 초기화
        for (int i = 1; i <= N; i++) {
            Arrays.fill(dist[i], 1000000);
            dist[i][i] = 0;
        }

        // 도로 정보 저장
        for (int[] r : road) {
            int a = r[0];
            int b = r[1];
            int c = r[2];

            dist[a][b] = Math.min(dist[a][b], c);
            dist[b][a] = Math.min(dist[b][a], c);
        }

        for (int k = 1; k <= N; k++) {
            for (int i = 1; i <= N; i++) {
                for (int j = 1; j <= N; j++) {
                    dist[i][j] = Math.min(
                            dist[i][j], dist[i][k] + dist[k][j]
                    );
                }
            }
        }

        // 배달 가능한 마을 개수 계산
        for (int i = 1; i <= N; i++) {
            if (dist[1][i] <= K) {
                answer++;
            }
        }

        return answer;
    }
}
