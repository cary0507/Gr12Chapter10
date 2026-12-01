import java.util.Scanner;

public class DateConvertor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String dateString = sc.nextLine();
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
        System.out.printf("%02d-%02d-%04d", month, day, year);
    }
}
