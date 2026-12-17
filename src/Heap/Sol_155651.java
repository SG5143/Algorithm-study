package Heap;

import java.util.*;

/*
호텔 대실
https://school.programmers.co.kr/learn/courses/30/lessons/155651
 */
public class Sol_155651 {

    public int solution(String[][] book_time) {
        // 배열 정렬 시작시간기준 ASC
        Arrays.sort(book_time, (a,b) -> a[0].compareTo(b[0]));

        // 우선순위 큐 -- 가장 낮은 값 오름차순으로 정렬
        PriorityQueue<Integer> rooms = new PriorityQueue<>();

        for(String[] book: book_time){
            int sTime = timeToInt(book[0]);
            int eTime = timeToInt(book[1]);

            if(!rooms.isEmpty() && rooms.peek() <= sTime) { // 가장 빨리 비는 시간 확인
                rooms.poll(); // 기존방을 청소후 배치할 수 있으면 목록에서 꺼냄
            }

            rooms.offer(eTime+10); // 방 추가
        }

        return rooms.size();
    }

    // 문자열 시간을 인트값으로 변경
    private int timeToInt(String time){
        String[] splitTime = time.split(":");
        int hour = Integer.parseInt(splitTime[0]) * 60;
        int minute = Integer.parseInt(splitTime[1]);
        return hour + minute;
    }

}
