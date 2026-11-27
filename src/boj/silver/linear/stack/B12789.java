package boj.silver.linear.stack;

// 실버3 12789 도키도키 간식드리미

import java.io.*;
import java.util.*;

public class B12789 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n  = Integer.parseInt(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());
        Stack<Integer> stack = new Stack<>();
        int next = 1;

        for (int i = 0; i < n; i++) {
            int num = Integer.parseInt(st.nextToken());

            if (num == next) {
                next++;
            } else {
                if (!stack.isEmpty() && stack.peek() < num) {
                    System.out.println("Sad");
                    return;
                }
                stack.push(num);
            }

            while (!stack.isEmpty() && stack.peek() == next) {
                stack.pop();
                next++;
            }
        }

        if (next == n + 1) {
            System.out.println("Nice");
        } else {
            System.out.println("Sad");
        }
    }
}
