package Simulation;

import java.util.*;

/*
카카오 앱 정리하기
https://school.programmers.co.kr/learn/courses/30/lessons/468374
 */
public class Sol_468374 {
    private int n;
    private int m;
    private Map<Integer, App> apps;
    private int[][] board;

    private class App {
        int row;
        int col;
        int size;

        App(int row, int col, int size) {
            this.row = row;
            this.col = col;
            this.size = size;
        }
    }

    public int[][] solution(int[][] board, int[][] commands) {
        this.n = board.length;
        this.m = board[0].length;
        this.apps = new HashMap<>();
        this.board = board;

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                int appId = board[i][j];

                if (appId != 0 && !apps.containsKey(appId)) {
                    int size = 1;

                    while (j + size < this.m && board[i][j + size] == appId) {
                        size++;
                    }

                    App app = new App(i, j, size);
                    apps.put(appId, app);

                    j += size - 1;
                }
            }
        }


        for (int[] command : commands) {
            int appId = command[0];
            int dir = command[1];

            // 1은 오른쪽, 2는 아래쪽, 3은 왼쪽, 4는 위쪽 방향을 나타냅니다.
            switch (dir) {
                case 1 -> bfs(appId, 0, 1);
                case 2 -> bfs(appId, 1, 0);
                case 3 -> bfs(appId, 0, -1);
                case 4 -> bfs(appId, -1, 0);
            }
        }

        return this.board;
    }

    private void bfs(int appId, int dr, int dc) {
        Queue<Integer> queue = new ArrayDeque<>();
        Set<Integer> queued = new HashSet<>();

        queue.offer(appId);
        queued.add(appId);

        while (!queue.isEmpty()) {
            int id = queue.poll();
            queued.remove(id);

            App app = apps.get(id);

            // 엡 이동 시 0으로 변경할 라인좌표
            int row = app.row + (dr == -1 ? app.size - 1 : 0);
            int col = app.col + (dc == -1 ? app.size - 1 : 0);

            // 지워지는 곳 처리
            for (int i = 0; i < app.size; i++) {
                int r = Math.floorMod(row + (i * Math.abs(dc)), n);
                int c = Math.floorMod(col + (i * Math.abs(dr)), m);

                if (board[r][c] == id) {
                    board[r][c] = 0;
                }
            }

            // 이동하는 라인 충돌확인
            for (int i = 0; i < app.size; i++) {
                int r = Math.floorMod(row + (dr * app.size) + (i * Math.abs(dc)), n);
                int c = Math.floorMod(col + (dc * app.size) + (i * Math.abs(dr)), m);

                int otherId = board[r][c];

                // 충돌한 다른 앱이 아직 큐에 등록되지 않았다면
                if (otherId != 0 && otherId != id && queued.add(otherId)) {
                    queue.offer(otherId);
                }

                board[r][c] = id;
            }

            // 앱 좌표 한칸 이동
            app.row = Math.floorMod(app.row + dr, n);
            app.col = Math.floorMod(app.col + dc, m);

            // 보드 바깥이면 추가이동
            if ((app.row + app.size > n) || (app.col + app.size > m)) {
                queued.add(id);
                queue.offer(id);
            }
        }
    }
}
