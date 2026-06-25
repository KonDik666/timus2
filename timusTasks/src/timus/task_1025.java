package timus;

import java.util.Arrays;
import java.util.Scanner;

public class task_1025 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int k = sc.nextInt();
        int[] a = new int[k];

        for (int i = 0; i < k; i++) {
            a[i] = sc.nextInt();
        }

        Arrays.sort(a);

        int districts = k / 2 + 1;
        int answer = 0;

        for (int i = 0; i < districts; i++) {
            answer += a[i] / 2 + 1;
        }

        System.out.println(answer);
    }
}
