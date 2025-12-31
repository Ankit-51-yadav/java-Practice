import java.util.Scanner;

class sumOddNum{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter num:");
        int num=sc.nextInt();
        int sum = oddSum(num);
        System.out.println("The sum is:" + sum);

    }
    public static int oddSum(int num){

        int sum = 0;
        int i = 1;
        while(i <=num){
            sum+=i;
            i +=2;

        }
        return sum;
    }

}