package boj.silver.linear.stack;

// 실버4 9012 괄호

import java.io.*;
import java.util.*;

public class B9012 {

    public  static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());

        for (int i = 0; i < t; i++) {
            String s = br.readLine();
            Stack<Character> stack = new Stack<>();

            boolean isValid = true;

            for (int j = 0; j < s.length(); j++) {
                if (s.charAt(j) == '(') {
                    stack.push(s.charAt(j));
                } else if (s.charAt(j) == ')') {
                    if (stack.isEmpty()) {
                        isValid = false;
                        break;
                    }
                    stack.pop();
                }
            }

            if (!stack.isEmpty())
                isValid = false;

            System.out.println(isValid ? "YES" : "NO");

        }
    }
}
