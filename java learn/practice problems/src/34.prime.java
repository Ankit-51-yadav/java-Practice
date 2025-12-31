import java.util.Scanner;

class prime {
        public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            System.out.print("Enter a number: ");
            int num =sc.nextInt();
            boolean isPrime = isPrime(num);
            if (isPrime) {
                System.out.println("Prime Number");
            } else{
                System.out.println("Not Prime Number");
            }
        }
    public static boolean isPrime(int num) {
        int i = 2;
        while (i < num) {
            if (num % i == 0) {
                return false;
            }
            i++;
        }
        return true;
    }

}
