package boj.bfs;

import java.io.*;
import java.util.*;

/**
 * 문제: 토마토 (7576)
 * 링크: https://acmicpc.net/problem/7576
 * 풀이 날짜: 2026-12-15
 * 유형: BFS
 * 소요 시간:
 * 복습 필요: ⭐ (1~3)
 * <p>
 * [접근] 왜 이 알고리즘을 떠올려야 했는지
 * <p>
 * [막힌 지점]
 * <p>
 * [소감]
 */
public class BJ7576 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int m = Integer.parseInt(st.nextToken()); // 가로
        int n = Integer.parseInt(st.nextToken()); // 세로

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        int[][] graph = new int[n][m];
        Queue<int[]> q = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            String[] temp = br.readLine().split(" ");
            for (int j = 0; j < m; j++) {
                graph[i][j] = Integer.parseInt(temp[j]);
                if (Integer.parseInt(temp[j]) == 1) {
                    q.add(new int[] {i, j});
                }
            }
        }

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int x = cur[0];
            int y = cur[1];

            for (int i = 0; i < 4; i++) {
                int nx = x + dx[i];
                int ny = y + dy[i];

                if (nx < 0 || nx >= n || ny < 0 || ny >= m) continue;
                if (graph[nx][ny] == -1 || graph[nx][ny] == 1) continue;

                if (graph[nx][ny] == 0) {
                    graph[nx][ny] = graph[x][y] + 1;
                    q.add(new int[] {nx, ny});
                }
            }
        }

        int result = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (graph[i][j] == 0) {      // 못 익은 토마토가 남아 있음
                    System.out.println(-1);
                    return;
                }
                result = Math.max(result, graph[i][j]);
            }
        }
        System.out.println(result - 1);
    }
}