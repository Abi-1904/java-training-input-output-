import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the ASCII value: ");
        int value = sc.nextInt();

        char character = (char) value;
        System.out.println("The ASCII character is: " + character);

    }
}