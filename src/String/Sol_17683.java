package String;

/*
[3차] 방금그곡
https://school.programmers.co.kr/learn/courses/30/lessons/17683
 */
public class Sol_17683 {
    public String solution(String m, String[] musicinfos) {
        String answer = "(None)";
        String neo = replaceSharp(m);
        int maxPlayTime = 0;

        for (String item : musicinfos) {
            String[] info = item.split(",");

            int playTime = getMinutes(info[0], info[1]);

            // 네오가 기억하는 멜로디보다 작으면 패스
            if (playTime < neo.length()) {
                continue;
            }

            String music = replaceSharp(info[3]);
            int musicLen = music.length();

            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < playTime; i++) {
                sb.append(music.charAt(i % musicLen));
            }

            if (sb.toString().contains(neo)) {
                if (playTime > maxPlayTime) {
                    maxPlayTime = playTime;
                    answer = info[2];
                }
            }
        }

        return answer;
    }

    private int getMinutes(String start, String end) {
        String[] startPart = start.split(":");
        int startTotal = Integer.parseInt(startPart[0]) * 60 + Integer.parseInt(startPart[1]);

        String[] endPart = end.split(":");
        int endTotal = Integer.parseInt(endPart[0]) * 60 + Integer.parseInt(endPart[1]);

        // 18:00 ~ 00:30 -> 6시간 30분 -> 390분
        if (endTotal < startTotal) {
            endTotal += 24 * 60;
        }

        return endTotal - startTotal;
    }

    private String replaceSharp(String music) {
        return music
                .replace("C#", "c")
                .replace("D#", "d")
                .replace("F#", "f")
                .replace("G#", "g")
                .replace("A#", "a");
    }
}
