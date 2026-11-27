package boj.bfs;

import java.io.*;
import java.util.*;

/**
 * 문제: 미로 탐색(2178)
 * 링크: https://acmicpc.net/problem/2178
 * 풀이 날짜: 2026-11-25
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
public class BJ2178 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, 1, -1};

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[][] graph = new int[n][m];
        int[][] visited = new int[n][m];
        for (int i = 0; i < n; i++) {
            String line = br.readLine();
            for (int j = 0; j < m; j++) {
                graph[i][j] = line.charAt(j) - '0';
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                visited[i][j] = 0;
            }
        }

        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{0, 0});
        visited[0][0] = 1;

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int x = cur[0];
            int y = cur[1];

            for (int k = 0; k < 4; k++) {
                int nx = x + dx[k];
                int ny = y + dy[k];

                if (nx < 0 || nx >= n || ny < 0 || ny  >= m)
                    continue;

                if (visited[nx][ny] == 1 || graph[nx][ny] == 0)
                    continue;

                if (visited[nx][ny] == 0 && graph[nx][ny] == 1) {
                    q.add(new int[]{nx, ny});
                    visited[nx][ny] = visited[x][y] + 1;
                }
            }
        }

        System.out.println(visited[n - 1][m - 1]);
    }
}