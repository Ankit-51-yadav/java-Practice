import java.util.Scanner;
class Table{
    public static void main(String[] args) {
      calculate();
    }

    public static void calculate(){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number: ");
        int num = input.nextInt();
        int i = 1;
        while(i < 11){
            System.out.println(num + "X" + i + "=" + num*i);
            i++;

        }

    }
}