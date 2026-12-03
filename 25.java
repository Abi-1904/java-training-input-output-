import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String addressLine1 = sc.nextLine();
        String addressLine2 = sc.nextLine();

        System.out.print(addressLine1 + "\n" + addressLine2);
        sc.close();
    }
}