package timus;

import java.util.Scanner;

public class task_1567 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        int ans = 0;

        for (char c : s.toCharArray()) {
            if (c == ' ' || c == '.') {
                ans += 1;
            } else if (c == ',') {
                ans += 2;
            } else if (c == '!') {
                ans += 3;
            } else {
                ans += (c - 'a') % 3 + 1;
            }
        }

        System.out.println(ans);
    }
}
