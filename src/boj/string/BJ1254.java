package boj.string;

import java.io.*;

/**
 * 문제: 팰린드롬 만들기 (1254)
 * 링크: https://acmicpc.net/problem/1254
 * 풀이 날짜: 2026-12-29
 * 유형: 투포인터
 * 소요 시간:
 * 복습 필요: ⭐ (1~3)
 * <p>
 * [접근] 왜 이 알고리즘을 떠올려야 했는지
 * <p>
 * [막힌 지점]
 * <p>
 * [소감]
 */
public class BJ1254 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String s = br.readLine();
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (isPalindrome(s, i)) break;
            count++;
        }

        System.out.println(s.length() + count);
    }

    private static boolean isPalindrome(String s, int start) {
        int left = start;
        int right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }

}