import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the  name: ");
        System.out.println("enter the roll number: ");
        String value1 = sc.next();
         int value2 = sc.nextInt();
        System.out.println("Name: " + value1 + "roll Number: " + value2);

    }
}