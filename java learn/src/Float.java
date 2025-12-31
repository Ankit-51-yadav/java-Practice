import java.util.Scanner;

//create a program to calculate product of two floating points numbers
public class Float {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a :");
        float a = sc.nextFloat();
        System.out.println("enter b :");
        float b = sc.nextFloat();

        float product = a*b;
        System.out.println("The product is: " + product);

    }
}
