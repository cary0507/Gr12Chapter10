/*
* Author: Cary
* Q5
* */

import java.util.Scanner;

public class HTMLStrings {
    private static int startClosing = 0;
    private static int endIndex = 0;

    public static boolean validHTML(String html){
        startClosing = html.indexOf(">");
        if (!html.startsWith("<") || startClosing == -1) return false;  // No start or closing

        String tag = html.substring(1, startClosing);  // Start < is literally at 0

        String endTag = "</"+tag+">";
        // endIndex = html.indexOf(endTag);  // It might have multiple end tags
        endIndex = html.length() - endTag.length();
        return html.endsWith(endTag);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        if (validHTML(s)){
            System.out.println(s.substring(startClosing + 1, endIndex));
        } else {
            System.out.println(s);
        }
    }
}
