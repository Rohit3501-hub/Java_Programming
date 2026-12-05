package Java_Logical_Program;

import java.util.Scanner;

public class PositiveORNegative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number : ");
        int num = sc.nextInt();

        if (num >=0) {
            System.out.println("The Number is Positive ");
        } else if (num <= 0) {
            System.out.println("The Number is Negative");
        } else{
            System.out.println("The number is Zero ");
        }

    }
}
