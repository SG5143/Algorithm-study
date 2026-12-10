// 리프 노드 수 최대화
// https://school.programmers.co.kr/learn/courses/30/lessons/468372

package DFS;

public class Sol_468372 {

    int SPLIT_LIMIT;
    int DIST_LIMIT;

    public int solution(int dist_limit, int split_limit) {
        SPLIT_LIMIT = split_limit;
        DIST_LIMIT = dist_limit;

        return dfs(1, 0, 1, 0);
    }

    int dfs(int current, int used, int split, int leaves) {
        int max = leaves + current;
        if (used == DIST_LIMIT) return max;

        int available = Math.min(current, DIST_LIMIT - used);
        for (int i = 1; i <= available; i++) {
            for (int j = 2; j <= 3; j++) {
                if (split * j > SPLIT_LIMIT) continue;

                int nextCurrent = i * j;
                int nextUsed = used + i;
                int nextSplit = split * j;
                int nextLeaves = leaves + current - i;
                max = Math.max(max, dfs(nextCurrent, nextUsed, nextSplit, nextLeaves));
            }
        }

        return max;
    }

    static void main() {
        Sol_468372 s = new Sol_468372();
        int result = s.solution(3, 6);
        System.out.println(result);
    }
}
