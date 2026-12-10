package Stack;

import java.util.Stack;

/*
큰 수 만들기
https://school.programmers.co.kr/learn/courses/30/lessons/42883
 */

public class Sol_42883 {
    public String solution(String number, int k) {
        Stack<Character> stack = new Stack<>();
        stack.push(number.charAt(0));

        for(int i = 1; i < number.length(); i++){
            char now = number.charAt(i);

            while(!stack.isEmpty() && stack.peek() < now && k > 0){
                stack.pop();
                k--;
            }
            stack.push(now);
        }

        while(k > 0){
            stack.pop();
            k--;
        }

        StringBuilder sb = new StringBuilder();

        for(char c : stack){
            sb.append(c);
        }

        return sb.toString();
    }
}
