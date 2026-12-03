import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number :");
        int octal = sc.nextInt();
        
        System.out.printf("the octal number is: "+ Integer.toOctalString(octal));

    }
}