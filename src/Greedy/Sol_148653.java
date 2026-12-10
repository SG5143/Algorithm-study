package Greedy;

/*
마법의 엘리베이터
https://school.programmers.co.kr/learn/courses/30/lessons/148653
 */
public class Sol_148653 {
    public int solution(int storey) {
        int answer = 0;

        while(storey > 0){
            int n = storey % 10;

            if(n > 5 || (n==5 && (storey / 10) % 10 >= 5)){
                answer += 10 - n;
                storey += 10 - n;
            } else{
                answer += n;
            }

            storey /= 10;
        }

        return answer;
    }
}
