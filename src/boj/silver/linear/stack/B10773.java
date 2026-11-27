package boj.silver.linear.stack;

// 실버4 10773 제로

import java.io.*;
import java.util.*;

public class B10773 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int k = Integer.parseInt(br.readLine());

        Stack<Integer> s = new Stack<>();

        for (int i = 0; i < k; i++) {
            int x = Integer.parseInt(br.readLine());

            if (x == 0) {
                s.pop();
            } else {
                s.push(x);
            }
        }

        List<Integer> list = new ArrayList<>(s);
        int sum = 0;
        for (int num : list) {
            sum += num;
        }

        System.out.print(sum);
    }
}
