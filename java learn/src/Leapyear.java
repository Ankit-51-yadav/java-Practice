//create a program that determines if a year is a leap year(
//consider condition like divisible by 4 but not 100, unless also divisible by 400)


import java.util.Scanner;

public class Leapyear {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter year:");
        int year=sc.nextInt();

        if(year%400==0 || (year%4 ==0 && year%100 !=0)){
            System.out.println("Leap year");
        }else{
            System.out.println("Not Leap year");
        }



    }
}
