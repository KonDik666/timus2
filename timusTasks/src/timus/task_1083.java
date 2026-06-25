package timus;

import java.util.Scanner;

public class task_1083 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long n = sc.nextLong();
        String s = sc.next();

        int step = s.length();

        long answer = 1;

        for (long i = n; i > 0; i -= step) {
            answer *= i;
        }

        System.out.println(answer);
    }
}
