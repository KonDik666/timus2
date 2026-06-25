package timus;

import java.util.Scanner;

public class task_1079 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int MAX = 100000;

        int[] a = new int[MAX];
        int[] mx = new int[MAX];

        a[0] = 0;
        a[1] = 1;

        mx[0] = 0;
        mx[1] = 1;

        for (int i = 2; i < MAX; i++) {
            if (i % 2 == 0) {
                a[i] = a[i / 2];
            } else {
                a[i] = a[i / 2] + a[i / 2 + 1];
            }

            mx[i] = Math.max(mx[i - 1], a[i]);
        }

        while (true) {
            int n = sc.nextInt();

            if (n == 0) {
                break;
            }

            System.out.println(mx[n]);
        }
    }
}
