package DFS;

import java.util.*;

/*
2021 KAKAO BLIND RECRUITMENT / 메뉴 리뉴얼
https://school.programmers.co.kr/learn/courses/30/lessons/72411
 */
public class Sol_72411 {

    private Map<String, Integer> map;

    public String[] solution(String[] orders, int[] course) {
        List<String> result = new ArrayList<>();

        for (int c : course) {
            map = new HashMap<>(); // 조합 빈도수 초기화

            for (String order : orders) {
                // 주문 문자열 정렬하기
                char[] chars = order.toCharArray();
                Arrays.sort(chars);
                String sortedOrder = new String(chars);

                // 코스 개수 만큼 맵에 문자열 추가
                dfs(sortedOrder, "", 0, c);
            }

            int max = 2;

            // 2명 이상이고 가장 많이 주문된 횟수 저장
            for (int count : map.values()) {
                max = Math.max(max, count);
            }

            // 가장 많이 주문된 조합 [result 배열]에 저장
            for (String key : map.keySet()) {
                if (map.get(key) == max) {
                    result.add(key);
                }
            }
        }

        // 오름차순 정렬 시 널을 꼭 추가해야됌 아니면 Comparator.naturalOrder()
        // 내림차순이면 Collections.resverseOrder()
        result.sort(null);

        // Java 11부터 새로 추가 -> 안 쓰는게 나아보임
        return result.toArray(String[]::new);

        // 배열 크기를 맞춰서 생성 : new String[0]
        // return result.toArray(new String[0]);
    }


    private void dfs(String order, String comb, int index, int length) {
        // 길이 충족 -> 배열 저장 후 나가기
        if (comb.length() == length) {
            map.put(comb, map.getOrDefault(comb, 0) + 1);
            return;
        }

        // 길이 충족 못시킬 경우 -> 나가기 (가지치기)
        if (order.length() - index < length - comb.length()) {
            return;
        }

        // 길이 충족 가능 시 dfs로 조합만들기
        for (int i = index; i < order.length(); i++) {
            dfs(order, comb + order.charAt(i), i + 1, length);
        }
    }
}
