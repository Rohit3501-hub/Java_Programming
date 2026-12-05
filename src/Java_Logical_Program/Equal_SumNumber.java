package Java_Logical_Program;

import java.util.Scanner;

public class Equal_SumNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1 Number : ");
        int a = sc.nextInt();

        System.out.println("Enter 2 Number : ");
        int b = sc.nextInt();

        if (a == b) {
            System.out.println("The sum of " + a + "= and= " + b + "==" + (a + b));
        } else {
            System.out.println("The double sum of the sum is :" + 2 * (a + b));
        }
    }
}
