package timus;

import java.util.Scanner;

public class task_1581 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int current = sc.nextInt();
        int count = 1;

        StringBuilder sb = new StringBuilder();

        for (int i = 1; i < n; i++) {
            int x = sc.nextInt();

            if (x == current) {
                count++;
            } else {
                sb.append(count).append(" ").append(current).append(" ");
                current = x;
                count = 1;
            }
        }

        sb.append(count).append(" ").append(current);

        System.out.println(sb);
    }
}
