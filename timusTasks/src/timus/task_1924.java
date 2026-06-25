package timus;

import java.util.Scanner;

public class task_1924 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long n = sc.nextLong();

        long sum = n * (n + 1) / 2;

        if (sum % 2 == 1) {
            System.out.println("grimy");
        } else {
            System.out.println("black");
        }
    }
}
