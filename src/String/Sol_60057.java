package String;

/*
문자열 압축
https://school.programmers.co.kr/learn/courses/30/lessons/60057
 */
public class Sol_60057 {
    public int solution(String s) {
        int answer = s.length();

        for (int size = 1; size <= s.length() / 2; size++) {
            StringBuilder sb = new StringBuilder();
            String prev = s.substring(0, size);
            int count = 1;

            for (int j = size; j < s.length(); j += size) {
                // 다음 검사할 영역 잘라내기 (최대크기 넘지않게 조절);
                String curr = s.substring(j, Math.min(j + size, s.length()));

                if (prev.equals(curr)) { // 같으면 카운트 ++
                    count++;
                } else {  // 다르면 카운트가 1이상일경우 카운트 + 이전값
                    if (count > 1) sb.append(count);
                    sb.append(prev);

                    // 다음 순회를 위해 prev, count 초기화
                    prev = curr;
                    count = 1;
                }
            }

            // 마지막 문자열 처리
            if (count > 1) sb.append(count);
            sb.append(prev);

            // 압축 완료 후 최솟값 갱신
            answer = Math.min(answer, sb.length());
        }

        return answer;
    }
}
