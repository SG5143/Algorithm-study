package BinarySearch;

import java.util.*;

// 선인장 숨기기
// https://school.programmers.co.kr/learn/courses/30/lessons/468379
public class Sol_468379 {
    public int[] solution(int m, int n, int h, int w, int[][] drops) {
        int[][] map = new int[m][n];
        int[][] prefix = new int[m + 1][n + 1];
        int[] answer = new int[2];

        // 비가 내리지 않는 칸 초기화
        for (int[] row : map) {
            Arrays.fill(row, drops.length + 1);
        }

        // 비가 내리는 순서 저장
        for (int i = 0; i < drops.length; i++) {
            int r = drops[i][0];
            int c = drops[i][1];

            map[r][c] = i + 1;
        }

        // 이분 탐색
        int left = 0;
        int right = drops.length;

        while (left <= right) {
            int mid = (left + right) / 2;

            // 누적합 생성
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    int value = map[i][j] <= mid ? 1 : 0;

                    prefix[i + 1][j + 1] =
                            prefix[i][j + 1]
                                    + prefix[i + 1][j]
                                    - prefix[i][j]
                                    + value;
                }
            }

            boolean possible = false;

            // 비를 맞지 않은 선인장 구역
            for (int i = 0; i <= m - h && !possible; i++) {
                for (int j = 0; j <= n - w; j++) {

                    int sum = prefix[i + h][j + w]
                            - prefix[i][j + w]
                            - prefix[i + h][j]
                            + prefix[i][j];

                    if (sum == 0) {
                        answer[0] = i;
                        answer[1] = j;
                        possible = true;
                        break;
                    }
                }
            }

            // 범위 조정
            if (possible) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return answer;
    }
}
