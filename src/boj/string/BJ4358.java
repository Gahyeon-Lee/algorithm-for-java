package boj.string;

import java.io.*;
import java.util.*;

/**
 * 문제: 생태학 (4358)
 * 링크: https://acmicpc.net/problem/4358
 * 풀이 날짜: 2026-12-29
 * 유형: 문자열
 * 소요 시간:
 * 복습 필요: ⭐ (1~3)
 * <p>
 * [접근] 왜 이 알고리즘을 떠올려야 했는지
 * <p>
 * [막힌 지점]
 * <p>
 * [소감]
 */
public class BJ4358 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        Map<String, Integer> map = new TreeMap<>();

        String line;
        while ((line = br.readLine()) != null && !line.isEmpty()) {
            map.put(line, map.getOrDefault(line, 0) + 1);
        }

        int total = map.values().stream().mapToInt(Integer::intValue).sum();
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            double result = (double) entry.getValue() / total * 100;
            System.out.printf("%s %.4f%n", entry.getKey(), result);
        }
    }
}