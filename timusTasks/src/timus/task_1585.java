package timus;

import java.util.HashMap;
import java.util.Scanner;

public class task_1585 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine());

        HashMap<String, Integer> map = new HashMap<>();

        String best = "";
        int max = 0;

        for (int i = 0; i < n; i++) {
            String name = sc.nextLine();

            int val = map.getOrDefault(name, 0) + 1;
            map.put(name, val);

            if (val > max) {
                max = val;
                best = name;
            }
        }

        System.out.println(best);
    }
}
