package BruteForce;

import java.util.*;

/*
비밀 코드 해독
https://school.programmers.co.kr/learn/courses/30/lessons/388352
 */
public class Sol_388352 {
    private List<int[]> list;
    private int n;

    public int solution(int n, int[][] q, int[] ans) {
        this.list = new ArrayList<>();
        this.n = n;

        // 5개의 수 전체 조합 생성 (오름차순)
        dfs(1, 0, new int[5]);

        boolean[] isDisabled = new boolean[list.size()];

        for (int i = 0; i < q.length; i++) {
            int[] input = q[i];
            for (int j = 0; j < list.size(); j++) {
                int count = 0; // 일치하는 갯수

                if (isDisabled[j]) continue; // 이미 지워진애면 건너뜀

                int[] code = list.get(j);
                for (int k = 0; k < input.length; k++) {
                    for (int l = 0; l < code.length; l++) {
                        if (input[k] == code[l]) {
                            count++;
                        }
                    }
                }

                if (count != ans[i]) {
                    isDisabled[j] = true; // 갯수가 같지 않은 애들 탈락처리
                }
            }
        }

        int answer = 0;

        for (boolean disabled : isDisabled) {
            answer = disabled ? answer : answer + 1; // 살아남은 애들 카운트
        }

        return answer;
    }

    private void dfs(int start, int depth, int[] code) {
        if (depth == 5) {
            this.list.add(code.clone());
            return;
        }

        int remaining = code.length - depth; // 가지치기 용

        for (int i = start; i <= this.n - remaining + 1; i++) {
            code[depth] = i;
            dfs(i + 1, depth + 1, code);
        }
    }
}
