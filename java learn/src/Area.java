import java.util.Scanner;

// Area of a Triangle
public class Area {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the base: ");
        float base = sc.nextFloat();
        System.out.print("enter the height:");
        float height = sc.nextFloat();

        double Area = 0.5 * base * height;
         System.out.println("The area is "+Area);

    }
}
