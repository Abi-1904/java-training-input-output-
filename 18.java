import java.util.Scanner;

class DateOfBirth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your date of birth (day month year): ");
        int day = sc.nextInt();
        int month = sc.nextInt();
        int year = sc.nextInt();

        System.out.printf("%02d/%02d/%04d%n", day, month, year);
        sc.close();
    }
}