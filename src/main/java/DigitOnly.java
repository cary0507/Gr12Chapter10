/*
* Author: Cary
* Q6
* */

import java.util.Scanner;

public class DigitOnly {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String delta = sc.nextLine();
        try {
            for (int i = 0; i < delta.length(); i++) {
                Integer.parseInt(delta.substring(i, i + 1));
            }
            System.out.println("yes");
        } catch (NumberFormatException e) {
            System.out.println("no");
        }
    }
}
