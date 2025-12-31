import java.util.Scanner;

class sumDigits {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num =input.nextInt();
        int sum=sumDigits(num) ;
        System.out.println("The Sum is: " + sum);
    }
    public static int sumDigits(int num){
        int sum = 0;
        while (num>0){
            sum+=num%10;
            num= num/10;
        }
        return sum;
    }
}
