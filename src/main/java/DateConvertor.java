/*
* Author: Cary
* Q1 + Q2
* */

import java.util.Scanner;

public class DateConvertor {
    public static String convertDate(String dateString) {
        int dayEndIndex = 2;
        try {
            Integer.parseInt(dateString.substring(0, dayEndIndex));
        } catch (Exception e) {
            dayEndIndex = 1;
        }
        int monthEndIndex = dayEndIndex + 3;
        try {
            Integer.parseInt(dateString.substring(dayEndIndex + 1, monthEndIndex));
        } catch (Exception e) {
            monthEndIndex -= 1;
        }
        int day = Integer.parseInt(dateString.substring(0, dayEndIndex));
        int month = Integer.parseInt(dateString.substring(dayEndIndex + 1, monthEndIndex));
        int year = Integer.parseInt(dateString.substring(monthEndIndex + 1));

        String date = "%02d-%02d-%04d";
        return String.format(date, month, day, year);
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String dateString = scan.nextLine();
        String convertedDate = convertDate(dateString);
        System.out.println(convertedDate);
    }
}
