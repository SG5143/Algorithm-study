package Math;

/*
숫자 카드 나누기
https://school.programmers.co.kr/learn/courses/30/lessons/135807
 */
public class Sol_135807 {
    public int solution(int[] arrayA, int[] arrayB) {
        int answer = 0;

        int gcdA = getGcd(arrayA);
        int gcdB = getGcd(arrayB);

        if (isValid(arrayB, gcdA)) {
            answer = Math.max(answer, gcdA);
        }

        if (isValid(arrayA, gcdB)) {
            answer = Math.max(answer, gcdB);
        }

        return answer;
    }

    private boolean isValid(int[] arr, int div) {
        for (int num : arr) {
            if (num % div == 0) return false;
        }
        return true;
    }

    private int getGcd(int[] arr) {
        int result = arr[0];

        for (int i = 1; i < arr.length; i++) {
            result = gcd(result, arr[i]);
            if (result == 1) break;
        }

        return result;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
