import java.util.Scanner;

public class StringStartWith {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String test = sc.nextLine();
        for (int i = 0; i < 10; i++) {
            String delta = sc.nextLine();
            if (test.startsWith(delta) || test.endsWith(delta)) {
                System.out.println("yes");
            } else {
                System.out.println("no");
            }
        }
    }
}
