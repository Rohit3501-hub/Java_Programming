package Java_Logical_Program;

import java.util.Scanner;

public class Divisible3Or5 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int num = sc.nextInt();
        if (num % 3 == 0 && num % 5 != 0) {
            System.out.println("ZIP");
        } else if (num % 5 == 0 && num % 3 != 0) {
            System.out.println("ZAP");
        } else if (num % 3 == 0 && num % 5 == 0) {
            System.out.println("ZIP ZAP");

        } else {
            System.out.println("Not Divisible by 3 or 5");

        }

    }
}


