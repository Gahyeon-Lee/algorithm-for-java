package basic;

import java.io.*;
import java.util.Scanner;
import java.util.StringTokenizer;

public class Grammar {
    public static void main(String[] args) throws IOException {


    }

    public void inOut() throws IOException {
        /*
         * =====================================================================
         * [입출력 — 코테 필수 정리]
         * =====================================================================
         *
         * 1. Scanner — 편하지만 느림. 입력 10만 줄 넘어가면 시간초과
         * 2. BufferedReader + InputStreamReader — 실질적 기본값
         * 3. StringTokenizer — split()보다 빠름
         * 4. split() / 정규식 — 편의용, 대신 느림
         * 5. BufferedWriter — 출력 많을 때 System.out.println 대신
         * 6. StringBuilder — 출력 다 모아서 한 번에 뱉기 (사실상 이게 제일 많이 씀)
         * 7. Integer.parseInt(), Long.parseLong(), Double.parseDouble()
         *
         * [실전 템플릿]
         * BufferedReader + StringTokenizer + StringBuilder 세트를 외워두기
         * =====================================================================
         */

        // ── 1. Scanner ──────────────────────────────────────────────────────
        Scanner sc = new Scanner(System.in);
        String scStr = sc.nextLine();       // 문자열 한 줄
        int scInt = sc.nextInt();           // 정수
        double scDouble = sc.nextDouble();  // 실수
        System.out.println(scStr + scInt + scDouble);
        sc.close();

        // ── 2. BufferedReader + InputStreamReader ────────────────────────────
        // readLine()은 줄 단위로 읽음. 속도가 Scanner보다 훨씬 빠름
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();        // "10 20 30" 같은 한 줄을 통째로 읽음
        int brInt = Integer.parseInt(br.readLine()); // 숫자 한 개짜리 줄

        // ── 3. StringTokenizer — split()보다 빠름 ───────────────────────────
        // "1 2 3" → 공백 기준으로 토큰 분리
        StringTokenizer st = new StringTokenizer(line);
        int a = Integer.parseInt(st.nextToken()); // 첫 번째 토큰
        int b = Integer.parseInt(st.nextToken()); // 두 번째 토큰
        System.out.println(st.countTokens());     // 남은 토큰 수

        // ── 4. split() / 정규식 — 편의용, 대신 느림 ────────────────────────
        // "1,2,3" → 쉼표 기준 분리
        String[] parts = line.split(",");
        String[] words = line.split("\\s+"); // 공백(여러 칸) 기준 분리

        // ── 5. BufferedWriter — 출력 많을 때 println 대신 ───────────────────
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        bw.write("hello");   // 문자열 출력
        bw.newLine();        // 줄바꿈
        bw.write(String.valueOf(42));
        bw.newLine();
        bw.flush();          // 반드시 flush() 해야 출력됨
        bw.close();

        // ── 6. StringBuilder — 출력 다 모아서 한 번에 뱉기 (제일 많이 씀) ──
        // 루프 안에서 println 대신 sb에 쌓고 마지막에 한 번에 출력
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= 5; i++) {
            sb.append(i).append("\n");
        }
        System.out.print(sb);

        // ── 7. 타입 변환 ────────────────────────────────────────────────────
        int parsed = Integer.parseInt("123");
        long parsedLong = Long.parseLong("9999999999");
        double parsedDouble = Double.parseDouble("3.14");

        // ── [실전 템플릿] BufferedReader + StringTokenizer + StringBuilder ──
        // N줄 입력받아 처리하는 기본 골격
        //
        //   BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        //   int n = Integer.parseInt(br.readLine().trim());
        //   StringBuilder sb = new StringBuilder();
        //   for (int i = 0; i < n; i++) {
        //       StringTokenizer st = new StringTokenizer(br.readLine());
        //       int x = Integer.parseInt(st.nextToken());
        //       int y = Integer.parseInt(st.nextToken());
        //       sb.append(x + y).append("\n");
        //   }
        //   System.out.print(sb);
    }
}

