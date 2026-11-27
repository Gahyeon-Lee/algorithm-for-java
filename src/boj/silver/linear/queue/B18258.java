package boj.silver.linear.queue;

// 실버4 18258 큐2

import java.io.*;
import java.util.*;

public class B18258 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int n = Integer.parseInt(br.readLine());

        int last = 0;

        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            String s = br.readLine();

            if (s.startsWith("push")) {
                int x = Integer.parseInt(s.substring(5));
                q.offer(x);
                last = x;
            } else if (s.equals("pop")) {
                if (!q.isEmpty()) {
                    sb.append(q.poll()).append("\n");
                } else {
                    sb.append(-1).append("\n");
                }
            } else if (s.equals("size")) {
                sb.append(q.size()).append("\n");
            } else if (s.equals("empty")) {
                if (q.isEmpty()) {
                    sb.append(1).append("\n");
                } else {
                    sb.append(0).append("\n");
                }
            } else if (s.equals("front")) {
                if (!q.isEmpty()) {
                    sb.append(q.peek()).append("\n");
                } else {
                    sb.append(-1).append("\n");
                }
            } else if (s.equals("back")) {
                if (!q.isEmpty()) {
                    sb.append(last).append("\n");
                } else {
                    sb.append(-1).append("\n");
                }
            }
        }

        System.out.print(sb);
    }
}
