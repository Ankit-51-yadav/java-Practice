import java.util.Scanner;
// write a user  program to swap two numbers
public class Assignment {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a:");
        int a = input.nextInt();
        System.out.println("Enter b:");
        int b = input.nextInt();
        int c = a;
        a = b;
        b = c;
        System.out.println("the new a is: ");
        System.out.println(a);
        System.out.println("the new b is: ");
        System.out.println(b);
    }




}