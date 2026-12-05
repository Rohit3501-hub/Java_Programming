package Java_Logical_Program;

import java.util.Scanner;

public class SmallestNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number  a : ");
        int a = sc.nextInt();
        System.out.println("Enter the number B : ");
        int b = sc.nextInt();

        System.out.println("Enter the number C : ");
        int c = sc.nextInt();

        if (a < b && a < c) {
            System.out.println("A is the smallest number");
        } else if (b < a && b < c) {
            System.out.println("B is the smallest number");
        }
        else if(c < a && c < a){
            System.out.println("C is the smallest number");

        }
        else{
            System.out.println("All number are equal");
        }

    }
}
