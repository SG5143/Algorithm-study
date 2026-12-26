package BFS;

import java.util.*;

/*
리코쳇 로봇
https://school.programmers.co.kr/learn/courses/30/lessons/169199
*/
public class Sol_169199 {

    private static class User {
        public int x;
        public int y;
        public int count;

        public User(int x, int y, int count) {
            this.x = x;
            this.y = y;
            this.count = count;
        }
    }

    public int solution(String[] board) {
        int height = board.length;
        int width = board[0].length();
        Queue<User> queue = new ArrayDeque<>();

        boolean[][] visited = new boolean[height][width]; // 추가

        // R 초기 위치 찾아 큐에 넣기
        for (int i = 0; i < height; i++) {
            boolean isFound = false;
            for (int j = 0; j < width; j++) {
                if (board[i].charAt(j) == 'R') {
                    isFound = true;
                    visited[i][j] = true;
                    queue.add(new User(i, j, 0));
                    break;
                }
            }
            if (isFound) break;
        }


        while (!queue.isEmpty()) {
            User user = queue.poll();

            // 왼쪽이동
            for (int i = user.y; i >= 0; i--) {
                if (i == 0 || board[user.x].charAt(i - 1) == 'D') {
                    if (board[user.x].charAt(i) == 'G') {
                        return user.count + 1;
                    }

                    if (user.y != i && !visited[user.x][i]) {
                        visited[user.x][i] = true;
                        User next = new User(user.x, i, user.count + 1);
                        queue.offer(next);
                    }
                    break;
                }
            }

            // 오른쪽이동
            for (int i = user.y; i < width; i++) {
                if (i == width - 1 || board[user.x].charAt(i + 1) == 'D') {
                    if (board[user.x].charAt(i) == 'G') {
                        return user.count + 1;
                    }

                    if (user.y != i && !visited[user.x][i]) {
                        visited[user.x][i] = true;
                        User next = new User(user.x, i, user.count + 1);
                        queue.offer(next);
                    }
                    break;
                }
            }

            // 위쪽이동
            for (int i = user.x; i >= 0; i--) {
                if (i == 0 || board[i - 1].charAt(user.y) == 'D') {
                    if (board[i].charAt(user.y) == 'G') {
                        return user.count + 1;
                    }

                    if (user.x != i && !visited[i][user.y]) {
                        visited[i][user.y] = true;
                        User next = new User(i, user.y, user.count + 1);
                        queue.offer(next);
                    }
                    break;
                }
            }

            // 아래쪽이동
            for (int i = user.x; i < height; i++) {
                if (i == height - 1 || board[i + 1].charAt(user.y) == 'D') {
                    if (board[i].charAt(user.y) == 'G') {
                        return user.count + 1;
                    }

                    if (user.x != i && !visited[i][user.y]) {
                        visited[i][user.y] = true;
                        User next = new User(i, user.y, user.count + 1);
                        queue.offer(next);
                    }
                    break;
                }
            }

        }
        return -1;
    }
}
