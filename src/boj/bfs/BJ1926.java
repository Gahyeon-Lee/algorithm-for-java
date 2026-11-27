package boj.bfs;

import java.io.*;
import java.util.*;

/**
 * 문제: 그림(1926)
 * 링크: https://acmicpc.net/problem/1926
 * 풀이 날짜: 2026-11-25
 * 유형: BFS
 * 소요 시간: 30분
 * 복습 필요: ⭐
 * <p>
 * [접근] 왜 이 알고리즘을 떠올려야 했는지
 * <p>
 * [막힌 지점]
 * <p>
 * [소감]
 */
public class BJ1926 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, 1, -1};

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[][] graph = new int[n][m];
        for (int i = 0; i < n; i++) {
            StringTokenizer row = new StringTokenizer(br.readLine());
            for (int j = 0; j < m; j++) {
                graph[i][j] = Integer.parseInt(row.nextToken());
            }
        }

        Queue<int[]> queue = new LinkedList<>();
        int paintCnt = 0;
        int maxCnt = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (graph[i][j] == 1) {
                    paintCnt++;
                    int cnt = 1;
                    queue.add(new int[] {i, j});
                    graph[i][j] = 0;

                    while (!queue.isEmpty()) {
                        int[] pos = queue.poll();
                        int x = pos[0];
                        int y = pos[1];

                        for (int k = 0; k < 4; k++) {
                            int nx = x + dx[k];
                            int ny = y + dy[k];

                            if (nx >= 0 && nx < n && ny >= 0 && ny < m && graph[nx][ny] == 1) {
                                graph[nx][ny] = 0;
                                queue.add(new int[]{nx, ny});
                                cnt += 1;
                            }
                        }
                    }

                    if (cnt > maxCnt) {
                        maxCnt = cnt;
                    }
                }
            }
        }

        System.out.println(paintCnt);
        System.out.println(maxCnt);
    }
}