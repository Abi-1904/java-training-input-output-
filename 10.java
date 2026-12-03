import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number :");
        String octal = sc.next();
        int decimal = Integer.parseInt(octal,8);
        System.out.printf("the decimal number is: "+ decimal);

    }
}