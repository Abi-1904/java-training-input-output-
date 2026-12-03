import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number :");
        int hexa = sc.nextInt();
        
        System.out.printf("the hexadecimal number is: "+ Integer.toHexString(hexa).toUpperCase());

    }
}