// 리프 노드 수 최대화
// https://school.programmers.co.kr/learn/courses/30/lessons/468372

package BinarySearch;

public class Sol_468372_1 {
    /*
    2분배 노드는 리프를 1개 증가시킨다 + 분배도를 x2.
    3분배 노드는 리프를 2개 증가시킨다 + 분배도를 x3.
     */

    public int solution(int dist_limit, int split_limit) {
        long answer = 1; // 구한 최대 리프 노드
        long width = 1; // 이전 노드를 전부 2분배로 만들었을때 노드

        // 앞쪽에 2분배를 얼마나 배치할지 결정
        for (int depth = 0; width <= split_limit; depth++) {

            // 이후에 가능한 3분배 단계 수 계산
            long product = width; // 누적 분배도를 계산
            long p3 = 1;

            while (product < split_limit / 3) {
                product *= 3;
                p3 *= 3;
            }

            // 사용 가능한 3분배 노드 개수
            long capacity = (p3 - 1) / 2;

            // 2분배를 하지 않은 경우
            if (depth == 0) {
                answer = Math.max(answer, 1 + 2 * Math.min(dist_limit, capacity));
            } else {
                // 2분배 단계에서 사용할 수 있는 최대 노드 수
                long maxTwo = width - 1;

                if (capacity == 0) {
                    answer = Math.max(answer, 1 + Math.min(dist_limit, maxTwo));
                } else {
                    // 3분배 단계로 넘길 노드 수를 이분 탐색
                    long left = 0;
                    long right = width;

                    while (left < right) {
                        long mid = (left + right + 1) / 2;

                        long cost = minCost(mid, depth);

                        if (cost + mid * capacity <= dist_limit) {
                            left = mid;
                        } else {
                            right = mid - 1;
                        }
                    }

                    // 최적값은 경계 부근에서 결정됨
                    for (long x = Math.max(1, left); x <= Math.min(width, left + 1); x++) {
                        long minTwo = minCost(x, depth);

                        if (minTwo > dist_limit) {
                            continue;
                        }

                        long maxBudget = Math.min(maxTwo, dist_limit);

                        // 2분배에 사용할 노드 수
                        long twoUsed = Math.max(minTwo, Math.min(maxBudget, (long) dist_limit - x * capacity));

                        long remain = dist_limit - twoUsed;

                        // 3분배에 사용할 노드 수
                        long threeUsed = Math.min(remain, x * capacity);

                        long leaves = 1 + twoUsed + 2 * threeUsed;

                        answer = Math.max(answer, leaves);
                    }
                }
            }
            width *= 2;
        }

        return (int) answer;
    }

    // depth까지 2분배해서 최소 x개의 노드를 확보하는 데 필요한 분배 노드 수
    private long minCost(long x, int depth) {
        long cost = 0;

        for (int i = 0; i < depth; i++) {
            x = (x + 1) / 2;
            cost += x;
        }

        return cost;
    }


    static void main() {
        Sol_468372_1 s = new Sol_468372_1();
        int result = s.solution(3, 6);
        System.out.println(result);
    }
}
