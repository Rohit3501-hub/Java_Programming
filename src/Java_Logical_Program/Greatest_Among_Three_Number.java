package Java_Logical_Program;

import java.util.Scanner;

public class Greatest_Among_Three_Number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number:");
        int a = sc.nextInt();
        System.out.println("Enter the Second NUmber:");
        int b = sc.nextInt();
        System.out.println("Enter the third number ");
        int c = sc.nextInt();

        if (a > b && a > c) {
            System.out.println("The greatest number is: " + a);
        } else if (b > a && b > c) {
            System.out.println("The greatest number is: " + b);
        } else {
            System.out.println("The greatest number is: " + c);
        }
    }
}