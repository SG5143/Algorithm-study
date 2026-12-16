package Math;

/*
두 원 사이의 정수 쌍
https://school.programmers.co.kr/learn/courses/30/lessons/181187
 */
public class Sol_181187 {
    public long solution(int r1, int r2) {
        long answer = 0;
        long squared1 = (long) r1 * r1;
        long squared2 = (long) r2 * r2;

        for (long x = 1; x <= r2; x++) { // 원을 4개의 범위로 쪼게서 계산
            double y1 = Math.sqrt(squared1 - x * x);
            double y2 = Math.sqrt(squared2 - x * x);

            long maxY = (long) Math.floor(y2); // 큰 원의 경우 내림

            long minY = 0;
            if (squared1 >= x * x) {
                minY = (long) Math.ceil(y1); // 작은 원의 경우 마이너스가 안될때 올림
            }

            answer += maxY - minY + 1; // 그 사이 점이 들어갈 개수
        }

        return answer * 4; // 1/4만 계산 했으니 4 곱해주기
    }
}
