// 중요한 단어를 스포 방지
// https://school.programmers.co.kr/learn/courses/30/lessons/468370
package Hash;

import java.util.*;

public class Sol_468370 {
    public int solution(String message, int[][] spoiler_ranges) {
        Set<String> normalWords = new HashSet<>();
        List<Word> spoilerWords = new ArrayList<>();

        int start = 0;

        for (int i = 0; i <= message.length(); i++) {
            if (i == message.length() || message.charAt(i) == ' ') {
                if (start < i) {
                    String word = message.substring(start, i);
                    int revealIndex = -1;

                    for (int j = 0; j < spoiler_ranges.length; j++) {
                        int[] range = spoiler_ranges[j];
                        if (start <= range[1] && i - 1 >= range[0]) {
                            revealIndex = j;
                        }
                    }

                    if (revealIndex == -1) {
                        normalWords.add(word);
                    } else {
                        spoilerWords.add(new Word(word, revealIndex, start));
                    }
                }
                start = i + 1;
            }
        }

        spoilerWords.sort(
                Comparator.comparingInt((Word w) -> w.revealIndex)
                        .thenComparingInt(w -> w.start)
        );

        Set<String> revealWords = new HashSet<>();
        int answer = 0;

        for (Word w : spoilerWords) {
            if (normalWords.contains(w.text)) continue;
            if (revealWords.add(w.text)) answer++;
        }

        return answer;
    }

    public static class Word {
        String text;
        int revealIndex;
        int start;

        Word(String text, int revealIndex, int start) {
            this.text = text;
            this.revealIndex = revealIndex;
            this.start = start;
        }
    }

    static void main() {
        Sol_468370 s = new Sol_468370();

        int[][] spoiler_ranges = new int[][]{{0, 3}, {23, 28}};
        int result = s.solution("here is muzi here is a secret message", spoiler_ranges);
        System.out.println(result);
    }
}
