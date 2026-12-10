// 노란불 신호등
// https://school.programmers.co.kr/learn/courses/30/lessons/468371
package Math;

public class Sol_468371 {
    public int solution(int[][] signals) {
        int[] sigTotal = new int[signals.length];
        for (int i = 0; i < signals.length; i++) {
            sigTotal[i] = signals[i][0] + signals[i][1] + signals[i][2];
        }

        int lcmLoop = sigTotal[0]; // 최대 반복횟수
        for (int i = 1; i < sigTotal.length; i++) {
            lcmLoop = (lcmLoop * sigTotal[i]) / gcd(lcmLoop, sigTotal[i]);
        }

        for (int time = 1; time <= lcmLoop; time++) {
            boolean allYellow = true;

            for (int i = 0; i < signals.length; i++) {
                int current = (time - 1) % sigTotal[i];

                if (current < signals[i][0] || current >= signals[i][0] + signals[i][1]) {
                    allYellow = false;
                    break;
                }
            }

            if (allYellow) return time;
        }

        return -1;
    }

    int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }

    static void main() {
        Sol_468371 s = new Sol_468371();

        int[][] signals = new int[][]{{2, 1, 2}, {5, 1, 1}};
        int result = s.solution(signals);
        System.out.println(result);
    }
}
