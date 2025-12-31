import java.util.Scanner;


class factorial {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num=sc.nextInt();
        long fact = factorialCalc(num) ;
        System.out.print("The factorial is:"  + fact);
    }

    public static long factorialCalc(int num){
        if(num<2){
            return 1;
        }
        long fact = 1;
        int i = 2;
        while(i<=num){
            fact *= i;
            i++;
        }
         return fact;
        }


    }

