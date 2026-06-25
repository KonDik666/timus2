package timus;

import java.util.Arrays;
import java.util.Scanner;

public class task_1196 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] students = new int[n];

        for (int i = 0; i < n; i++) {
            students[i] = sc.nextInt();
        }

        Arrays.sort(students);

        int m = sc.nextInt();
        int answer = 0;

        for (int i = 0; i < m; i++) {
            int x = sc.nextInt();

            if (Arrays.binarySearch(students, x) >= 0) {
                answer++;
            }
        }

        System.out.println(answer);
    }
}
