import java.util.Scanner;

public class Arithmetic {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.print("The value of a is " );
        int a = input.nextInt();
        System.out.print("The value of b is " );
        int b = input.nextInt();


        // for sum
        int sum = a + b;
        System.out.println("The sum is " + sum);

        //for subtraction

        int sub = a-b;
        System.out.println("The value of sub is " + sub);


        // for multiplication
        int mul = a*b;
        System.out.println("The value of mul is " + mul);



        //for division
        int div = a/b;
        System.out.println("The value of div is " + div);

        //for modulus
        int mod = a%b;
        System.out.println("The value of mod is " + mod);

    }
}
