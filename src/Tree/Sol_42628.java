package Tree;

import java.util.*;

/*
이중우선순위큐
https://school.programmers.co.kr/learn/courses/30/lessons/42628
 */
public class Sol_42628 {

    public int[] solution(String[] operations) {
        TreeMap<Integer, Integer> map = new TreeMap<>();

        for (int i = 0; i < operations.length; i++) {
            String[] list = operations[i].split(" ");

            int value = Integer.parseInt(list[1]);

            if (list[0].equals("I")) {
                map.put(value, map.getOrDefault(value, 0) + 1);
                continue;
            }

            if (!map.isEmpty()) {
                int key = value == -1
                        ? map.firstKey()
                        : map.lastKey();

                if (map.get(key) == 1) {
                    map.remove(key);
                } else {
                    map.put(key, map.get(key) - 1);
                }
            }
        }

        if(map.isEmpty()){
            return new int[]{0,0};
        }

        int min = map.firstKey();
        int max = map.lastKey();

        return new int[]{max, min};
    }
}
