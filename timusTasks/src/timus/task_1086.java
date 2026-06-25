package timus;

import java.util.ArrayList;
import java.util.Scanner;

public class task_1086 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> primes = new ArrayList<>();

        for (int x = 2; primes.size() < 15000; x++) {
            boolean prime = true;

            for (int p : primes) {
                if ((long) p * p > x) {
                    break;
                }

                if (x % p == 0) {
                    prime = false;
                    break;
                }
            }

            if (prime) {
                primes.add(x);
            }
        }

        int k = sc.nextInt();

        while (k-- > 0) {
            int n = sc.nextInt();
            System.out.println(primes.get(n - 1));
        }
    }
}
