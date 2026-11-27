package templates.datastructure.linear.array;

import java.io.*;
import java.util.*;

public class B10818 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine(), " ");

        int max_num = -1000001;
        int min_num = 1000001;

        for (int i = 0; i < n; i++) {
            int number = Integer.parseInt(st.nextToken());

            if (number > max_num) {
                max_num = number;
            }

            if (number < min_num) {
                min_num = number;
            }
        }

        System.out.print(min_num + " " + max_num);
    }
}
