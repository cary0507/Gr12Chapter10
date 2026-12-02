/*
* Author: Cary
* Q4
* */

import java.util.Scanner;

public class StringStartWith {
    public static boolean startOrEnd(String str, String delta) {
        int deltaLen = delta.length();
        String start  = str.substring(0, deltaLen);
        String end = str.substring(str.length() - deltaLen);
        return start.equals(delta) || end.equals(delta);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String test = sc.nextLine();
        for (int i = 0; i < 10; i++) {
            String delta = sc.nextLine();
            if (startOrEnd(test, delta)) {
                System.out.println("yes");
            } else {
                System.out.println("no");
            }
        }
    }
}
