package Math;

/*
124 나라의 숫자
https://school.programmers.co.kr/learn/courses/30/lessons/12899
 */
public class Sol_12899 {
    public String solution(int n) {
        long num = 0;
        long i = 1;

        while (n > 0) {
            int mod;
            switch (n % 3) {
                case 1 -> mod = 1;
                case 2 -> mod = 2;
                default -> mod = 4;
            }

            num += (long) mod * i;

            n /= 3;
            if (mod == 4) n--;

            i *= 10;
        }

        return Long.toString(num);
    }
}
