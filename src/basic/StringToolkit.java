package basic;

import java.util.*;

public class StringToolkit {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== String Toolkit =====");
            System.out.println("1.  숫자 ↔ 문자열, 진법 변환");
            System.out.println("2.  문자열 뒤집기");
            System.out.println("3.  문자 정렬");
            System.out.println("4.  알파벳 카운팅 배열");
            System.out.println("5.  팰린드롬 검사");
            System.out.println("6.  아나그램 검사");
            System.out.println("7.  부분 문자열 탐색");
            System.out.println("8.  문자열 분리 & 합치기");
            System.out.println("9.  Character 판별 API");
            System.out.println("10. 문자열 압축 (RLE)");
            System.out.println("11. 문자 제거 & 치환");
            System.out.println("12. 문자열 순열 생성");
            System.out.println("0.  exit");
            System.out.print("선택: ");

            String input = sc.nextLine().trim();
            System.out.println();

            switch (input) {
                case "1"  -> convertNumberAndString();
                case "2"  -> reverseString();
                case "3"  -> sortString();
                case "4"  -> countAlphabet();
                case "5"  -> checkPalindrome();
                case "6"  -> checkAnagram();
                case "7"  -> searchSubstring();
                case "8"  -> splitAndJoin();
                case "9"  -> characterUtils();
                case "10" -> runLengthEncoding();
                case "11" -> replaceAndRemove();
                case "12" -> generatePermutations();
                case "0"  -> { System.out.println("종료합니다."); sc.close(); return; }
                default   -> System.out.println("없는 번호입니다. 다시 입력해주세요.");
            }
        }
    }

    // ① 숫자 ↔ 문자열 변환 + 진법 변환
    static void convertNumberAndString() {
        // int -> String
        String s1 = String.valueOf(123);
        String s2 = Integer.toString(123);
        System.out.println("[int -> String] " + s1 + " / " + s2);

        // String -> int
        int n1 = Integer.parseInt("456");
        System.out.println("[String -> int] " + n1);

        // char -> int (숫자 문자 한 개)
        int n2 = '9' - '0';
        System.out.println("[char '9' -> int] " + n2);

        // char -> String
        String s3 = String.valueOf('A');
        System.out.println("[char -> String] " + s3);

        // 진법 변환
        System.out.println("[10진수 10 -> 2진수] " + Integer.toBinaryString(10));   // "1010"
        System.out.println("[10진수 255 -> 16진수] " + Integer.toHexString(255));   // "ff"
        System.out.println("[10진수 8 -> 8진수] " + Integer.toOctalString(8));      // "10"
        System.out.println("[2진수 \"1010\" -> 10진수] " + Integer.parseInt("1010", 2));   // 10
        System.out.println("[16진수 \"ff\" -> 10진수] " + Integer.parseInt("ff", 16));     // 255
        System.out.println("[N진수 -> 10진수] " + Integer.parseInt("12", 3));              // 5 (1*3+2)
    }

    // ② 문자열 뒤집기
    static void reverseString() {
        // 아래 두 방식 모두 O(N)의 시간복잡도를 가짐
        String s = "Hello";

        // StringBuilder 이용 (가장 일반적)
        String reversed = new StringBuilder(s).reverse().toString();
        System.out.println("[reverse] " + reversed); // "olleH"

        // char[] 이용 (직접 구현)
        // 투포인터 등에 이용될 수 있으므로 외워둬야 함! (부분 뒤집기나 조건부 뒤집기)
        char[] chars = s.toCharArray();
        int l = 0, r = chars.length - 1;
        while (l < r) {
            char tmp = chars[l];
            chars[l++] = chars[r];
            chars[r--] = tmp;
        }
        System.out.println("[reverse by swap] " + new String(chars)); // "olleH"
    }

    // ③ 문자 정렬
    // O(n log n) time, O(n) space
    static void sortString() {
        String s = "banana";

        // 오름차순 — char[]는 dual-pivot quicksort (primitive라 boxing 없음)
        char[] chars = s.toCharArray();
        Arrays.sort(chars);
        System.out.println("[오름차순] " + new String(chars)); // "aaabnn"

        // 내림차순 — Comparator 쓰려면 Character[]로 boxing 필요 → 추가 O(n) 공간
        Character[] boxed = new Character[s.length()];
        for (int i = 0; i < s.length(); i++) boxed[i] = s.charAt(i);
        Arrays.sort(boxed, Comparator.reverseOrder());
        StringBuilder sb = new StringBuilder();
        for (char c : boxed) sb.append(c);
        System.out.println("[내림차순] " + sb); // "nnbaaa"

        // 문자열 배열 정렬
        String[] words = {"banana", "apple", "cherry"};
        Arrays.sort(words);
        System.out.println("[문자열 배열 정렬] " + Arrays.toString(words));

        // 길이 기준 정렬
        Arrays.sort(words, Comparator.comparingInt(String::length));
        System.out.println("[길이순 정렬] " + Arrays.toString(words));
    }

    // ④ 알파벳 카운팅 배열
    // O(n) time
    static void countAlphabet() {
        String s = "programming";

        // int[26]: O(1) space — 입력 크기와 무관하게 고정 26칸
        int[] count = new int[26];
        for (char c : s.toCharArray()) count[c - 'a']++;

        for (int i = 0; i < 26; i++) {
            if (count[i] > 0)
                System.out.printf("[count] '%c': %d%n", (char)('a' + i), count[i]);
        }

        // HashMap: O(k) space (k = 고유 문자 수) — 한글/특수문자 포함할 때 사용
        // 해시 충돌·오토박싱 오버헤드가 있어서 소문자 전용이면 int[26]이 더 빠름
        Map<Character, Integer> map = new HashMap<>();
        for (char c : s.toCharArray()) map.put(c, map.getOrDefault(c, 0) + 1);
        System.out.println("[Map count] " + map);
    }

    // ⑤ 팰린드롬(회문) 검사
    static void checkPalindrome() {
        String[] tests = {"racecar", "hello", "level", "A man a plan a canal Panama"};

        for (String s : tests) {
            System.out.printf("[%s] 팰린드롬: %b%n", s, isPalindrome(s));
            System.out.printf("[%s] 팰린드롬(공백·대소문자 무시): %b%n", s, isPalindromeLoose(s));
        }
    }

    private static boolean isPalindrome(String s) {
        int l = 0, r = s.length() - 1;
        while (l < r) {
            if (s.charAt(l++) != s.charAt(r--)) return false;
        }
        return true;
    }

    private static boolean isPalindromeLoose(String s) {
        // 알파벳/숫자만 남기고 소문자로
        String clean = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        return isPalindrome(clean);
    }

    // ⑥ 아나그램 검사
    static void checkAnagram() {
        String[][] pairs = {{"listen", "silent"}, {"hello", "world"}, {"anagram", "nagaram"}};

        for (String[] pair : pairs) {
            System.out.printf("[%s, %s] 아나그램: %b%n",
                pair[0], pair[1], isAnagram(pair[0], pair[1]));
        }
    }

    // O(n) time, O(1) space — 두 문자열을 정렬해서 비교하면 O(n log n)이므로 이 방식이 더 유리
    private static boolean isAnagram(String a, String b) {
        if (a.length() != b.length()) return false;
        int[] count = new int[26];
        for (char c : a.toCharArray()) count[c - 'a']++;
        for (char c : b.toCharArray()) {
            if (--count[c - 'a'] < 0) return false;
        }
        return true;
    }

    // ⑦ 부분 문자열 탐색
    static void searchSubstring() {
        String s = "abcdefabcdef";
        String target = "cde";

        // contains/indexOf: Java 내부 구현은 최악 O(n*m) — 텍스트·패턴이 크면 KMP로 교체
        System.out.println("[contains] " + s.contains(target));            // true
        System.out.println("[indexOf 첫번째] " + s.indexOf(target));       // 2
        System.out.println("[indexOf 두번째] " + s.indexOf(target, 3));    // 8
        System.out.println("[lastIndexOf] " + s.lastIndexOf(target));      // 8
        System.out.println("[startsWith] " + s.startsWith("abc"));         // true
        System.out.println("[endsWith] " + s.endsWith("def"));             // true
        System.out.println("[substring(2,5)] " + s.substring(2, 5));      // "cde"

        // KMP: O(n+m) time, O(m) space — 같은 패턴을 여러 번 검색할 때 특히 유리
        System.out.println("[KMP indexOf] " + kmpSearch(s, target));       // 2
    }

    private static int kmpSearch(String text, String pattern) {
        int n = text.length(), m = pattern.length();
        int[] fail = new int[m];
        for (int i = 1, j = 0; i < m; i++) {
            while (j > 0 && pattern.charAt(i) != pattern.charAt(j)) j = fail[j - 1];
            if (pattern.charAt(i) == pattern.charAt(j)) fail[i] = ++j;
        }
        for (int i = 0, j = 0; i < n; i++) {
            while (j > 0 && text.charAt(i) != pattern.charAt(j)) j = fail[j - 1];
            if (text.charAt(i) == pattern.charAt(j)) {
                if (j == m - 1) return i - m + 1;
                j++;
            }
        }
        return -1;
    }

    // ⑧ 문자열 분리 & 합치기
    static void splitAndJoin() {
        String csv = "apple,banana,,cherry";

        // split (빈 문자열 포함하려면 -1)
        String[] parts = csv.split(",", -1);
        System.out.println("[split] " + Arrays.toString(parts));         // ["apple","banana","","cherry"]
        System.out.println("[split 기본] " + Arrays.toString(csv.split(","))); // 빈 문자열 제거됨

        // 공백 기준 분리 (연속 공백 처리)
        String sentence = "  hello   world  ";
        String[] words = sentence.trim().split("\\s+");
        System.out.println("[공백 split] " + Arrays.toString(words));    // ["hello","world"]

        // join
        System.out.println("[join] " + String.join(" - ", parts));

        // 루프 안에서 str += x 는 매번 새 객체 생성 → O(n²) 주의
        // StringBuilder.append는 O(1) amortized → 루프 연결은 반드시 StringBuilder 사용
        StringBuilder sb = new StringBuilder();
        for (String p : parts) sb.append(p).append("|");
        sb.deleteCharAt(sb.length() - 1); // 마지막 구분자 제거
        System.out.println("[StringBuilder join] " + sb);

        // StringTokenizer (구분자 여러 개일 때 유용)
        StringTokenizer st = new StringTokenizer("a:b,c;d", ":,;");
        while (st.hasMoreTokens()) System.out.print(st.nextToken() + " ");
        System.out.println();
    }

    // ⑨ Character 판별 API
    static void characterUtils() {
        char[] samples = {'A', 'z', '5', ' ', '!', '가'};

        for (char c : samples) {
            System.out.printf("'%c' → 알파벳:%b 숫자:%b 대문자:%b 소문자:%b 공백:%b%n",
                c,
                Character.isLetter(c),
                Character.isDigit(c),
                Character.isUpperCase(c),
                Character.isLowerCase(c),
                Character.isWhitespace(c));
        }

        // 대소문자 변환
        System.out.println("[toLowerCase] " + "HELLO".toLowerCase());
        System.out.println("[toUpperCase] " + "hello".toUpperCase());

        // 알파벳 거리 계산 (자주 쓰임)
        System.out.println("['a'~'z' 인덱스] " + ('z' - 'a')); // 25
    }

    // ⑩ 문자열 압축 (Run-Length Encoding) — 코테 단골
    static void runLengthEncoding() {
        String[] tests = {"aabbbcccc", "aaaa", "abc"};

        for (String s : tests) {
            System.out.println("[RLE] " + s + " -> " + rle(s));
        }
    }

    private static String rle(String s) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < s.length()) {
            char c = s.charAt(i);
            int cnt = 0;
            while (i < s.length() && s.charAt(i) == c) { i++; cnt++; }
            sb.append(c);
            if (cnt > 1) sb.append(cnt);
        }
        // 압축이 더 길면 원본 반환
        return sb.length() < s.length() ? sb.toString() : s;
    }

    // ⑪ 문자 제거 & 치환
    // replaceAll은 호출마다 정규식 컴파일 → 루프 안에서 반복 호출하면 성능 저하
    // 반복 사용 시 Pattern.compile()로 미리 컴파일해두고 재사용할 것
    static void replaceAndRemove() {
        String s = "Hello, World! Hello!";

        System.out.println("[replace 첫번째만] " + s.replaceFirst("Hello", "Hi"));
        System.out.println("[replace 전체] " + s.replace("Hello", "Hi"));
        System.out.println("[replaceAll 정규식] " + s.replaceAll("[^a-zA-Z]", "")); // 알파벳만 남기기
        System.out.println("[특수문자 제거] " + s.replaceAll("[!,]", ""));
        System.out.println("[공백 제거] " + s.replaceAll("\\s", ""));
        System.out.println("[trim] " + "   hello   ".trim());
        System.out.println("[strip(유니코드)] " + "　hello　".strip()); // 전각 공백도 제거
    }

    // ⑫ 문자열 순열 생성 — DFS 백트래킹
    // O(n! * n) time, O(n) stack space — n=10이면 3,628,800개, n≥12는 TLE 위험
    static void generatePermutations() {
        String s = "ABC";
        List<String> result = new ArrayList<>();
        permute(s.toCharArray(), 0, result);
        System.out.println("[순열 수] " + result.size()); // 6
        System.out.println("[순열 목록] " + result);

        // 중복 문자 포함된 경우 (TreeSet으로 중복 제거)
        String dup = "AAB";
        Set<String> unique = new TreeSet<>();
        permuteUnique(dup.toCharArray(), 0, unique);
        System.out.println("[중복 제거 순열] " + unique);
    }

    private static void permute(char[] chars, int start, List<String> result) {
        if (start == chars.length) { result.add(new String(chars)); return; }
        for (int i = start; i < chars.length; i++) {
            swap(chars, start, i);
            permute(chars, start + 1, result);
            swap(chars, start, i);
        }
    }

    private static void permuteUnique(char[] chars, int start, Set<String> result) {
        if (start == chars.length) { result.add(new String(chars)); return; }
        for (int i = start; i < chars.length; i++) {
            swap(chars, start, i);
            permuteUnique(chars, start + 1, result);
            swap(chars, start, i);
        }
    }

    private static void swap(char[] chars, int i, int j) {
        char tmp = chars[i]; chars[i] = chars[j]; chars[j] = tmp;
    }
}
