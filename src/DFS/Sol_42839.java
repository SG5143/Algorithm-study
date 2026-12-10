// 소수 찾기
// https://school.programmers.co.kr/learn/courses/30/lessons/42839
package DFS;

import java.util.*;

public class Sol_42839 {
    Set<Integer> results = new HashSet<>();
    char[] digits;
    boolean[] visited;
    boolean[] isPrime;

    public int solution(String numbers) {
        digits = numbers.toCharArray();
        visited = new boolean[digits.length];

        char[] temp = digits.clone();
        Arrays.sort(temp);

        StringBuilder sb = new StringBuilder();
        for (int i = temp.length - 1; i >= 0; i--) {
            sb.append(temp[i]);
        }
        int maxVal = Integer.parseInt(sb.toString());

        if (maxVal >= 2) sieve(maxVal); // 미리 소수 구해놓기

        dfs(0);

        int count = 0;
        for (int num : results) {
            if (isPrime[num]) count++;
        }

        return count;
    }

    void sieve(int n) {
        isPrime = new boolean[n + 1];
        Arrays.fill(isPrime, true);
        isPrime[0] = isPrime[1] = false;

        for (int p = 2; p * p <= n; p++) {
            if (isPrime[p]) {
                for (int i = p * p; i <= n; i += p) {
                    isPrime[i] = false;
                }
            }
        }
    }

    void dfs(int currentNum) {
        if (currentNum > 1) results.add(currentNum);

        for (int i = 0; i < digits.length; i++) {
            if (!visited[i]) {
                visited[i] = true;
                dfs(currentNum * 10 + (digits[i] - '0'));
                visited[i] = false;
            }
        }
    }

    static void main() {
        Sol_42839 s = new Sol_42839();
        int a = s.solution("011");
        System.out.println(a);
    }

}
