import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the character :");
        char character = sc.next().charAt(0);
        int asci = (int) character;
        System.out.printf("the asci value is: "+ asci);

    }
}