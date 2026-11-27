package templates.datastructure.linear.array;

import java.io.*;
import java.util.*;

public class B10871 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int x = Integer.parseInt(st.nextToken());

        int[] arr = new int[n];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            int num = Integer.parseInt(st.nextToken());
            arr[i] = num;
        }

        StringBuilder sb = new StringBuilder();
        for (int num : arr) {
            if (num < x) {
                sb.append(num).append(" ");
            }
        }

        System.out.println(sb);
    }
}
