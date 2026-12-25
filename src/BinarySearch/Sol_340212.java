package BinarySearch;

/*
[PCCP 기출문제] 2번 / 퍼즐 게임 챌린지
https://school.programmers.co.kr/learn/courses/30/lessons/340212
 */
public class Sol_340212 {
    private int[] diffs;
    private int[] times;
    private long limit;
    private int answer;

    public int solution(int[] diffs, int[] times, long limit) {
        this.diffs = diffs;
        this.times = times;
        this.limit = limit;

        int maxLevel = 0;
        for (int diff : diffs) {
            if (maxLevel < diff) {
                maxLevel = diff;
            }
        }

        answer = maxLevel;
        search(1, maxLevel);

        return answer;
    }

    private void search(int min, int max) {
        if (min > max) {
            return;
        }

        int myLevel = min + (max - min) / 2;
        long time = 0;
        boolean isClear = true;

        for (int i = 0; i < diffs.length; i++) {
            int time_cur = times[i];

            if (myLevel >= diffs[i]) {
                // 난이도 통과 가능하면 그냥 추가
                time += time_cur;
            } else {
                // diffs[0] = 1 이므로 예외 처리 안한상태
                long time_prev = times[i - 1];
                // 재시도 시간 추가
                time += (time_cur + time_prev) * (diffs[i] - myLevel);
                // 현재 단계 통과 시간 추가
                time += time_cur;
            }

            if (time > limit) {
                // 불가능 표시
                isClear = false;
                break;
            }
        }

        if (isClear) {
            answer = myLevel;
            search(min, myLevel - 1);
        } else {
            search(myLevel + 1, max);
        }
    }
}
