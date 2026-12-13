package BFS;

import java.util.*;
/*
미로 탈출
https://school.programmers.co.kr/learn/courses/30/lessons/159993
 */
public class Sol_159993 {

    private static final int[][] DIRECTIONS = {
            {-1, 0}, {1, 0}, {0, -1}, {0, 1}
    };

    public int solution(String[] maps) {
        int rows = maps.length;
        int cols = maps[0].length();
        int[][] distance = new int[rows][cols];
        Queue<int[]> queue = new ArrayDeque<>();

        for (int row = 0; row < rows; row++) {
            Arrays.fill(distance[row], -1);

            int leverCol = maps[row].indexOf('L');
            if (leverCol >= 0) {
                distance[row][leverCol] = 0;
                queue.offer(new int[]{row, leverCol});
            }
        }

        int distanceToStart = -1;
        int distanceToExit = -1;

        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int row = current[0];
            int col = current[1];
            char cell = maps[row].charAt(col);

            if (cell == 'S') {
                distanceToStart = distance[row][col];
            } else if (cell == 'E') {
                distanceToExit = distance[row][col];
            }

            if (distanceToStart >= 0 && distanceToExit >= 0) {
                return distanceToStart + distanceToExit;
            }

            for (int[] direction : DIRECTIONS) {
                int nextRow = row + direction[0];
                int nextCol = col + direction[1];

                if (nextRow < 0 || nextRow >= rows || nextCol < 0 || nextCol >= cols) {
                    continue;
                }

                if (maps[nextRow].charAt(nextCol) == 'X'
                        || distance[nextRow][nextCol] != -1) {
                    continue;
                }

                distance[nextRow][nextCol] = distance[row][col] + 1;
                queue.offer(new int[]{nextRow, nextCol});
            }
        }

        return -1;
    }
}
