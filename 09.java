import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number :");
        String hexa = sc.next();
        int decimal = Integer.parseInt(hexa,16);
        System.out.printf("the decimal number is: "+ decimal);

    }
}