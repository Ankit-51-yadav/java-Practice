import java.util.Scanner;

class lcm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number:");
        int first = sc.nextInt();
         System.out.print("Enter second number:");
         int second = sc.nextInt();
         int lcm = lcmCalc(first,second);
         System.out.print("The lcm is:" + lcm);
    }
    public static int lcmCalc(int first, int second){
        int i = 1;
        while(true){
            int factor = first*i;
            if(factor % second == 0){
                return factor;
            }
            i++;
        }

    }
}
