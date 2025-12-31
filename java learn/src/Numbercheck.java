import java.util.Scanner;
// 15)create a program that determines if a number is positive, negative or zero.
public class Numbercheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

//        System.out.print("Enter a number: ");
//        float number = sc.nextFloat();
//
//        if(number>0){
//            System.out.println("The number is positive");}
//            else if(number<0) {
//            System.out.println("The number is negative");
//        }else {
//            System.out.println("The number is 0");
//
//        }


// 16) create a program that determines if a number is odd or even
        System.out.print("Enter num:");
        int num = sc.nextInt();

        if (num % 2 == 0) {
            System.out.println("The number is Even");
        } else {
            System.out.println("The number is Odd");
        }
    }
}
