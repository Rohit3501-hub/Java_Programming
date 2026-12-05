package Java_Logical_Program;

import java.util.Scanner;

public class ProductofNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the 1 Number : ");
        int num1 = sc.nextInt();

        System.out.println("Enter the 2 Number : ");
        int num2 = sc.nextInt();

        System.out.println("Enter the 3 Number : ");
        int num3 = sc.nextInt();

        if (num1 != 7 && num2 != 7 && num3 != 7) {
            System.out.println(num1 + num2 + num3 + "=" + num1*num2*num3);
        } else if (num1 == 7 && num2 != 7 && num3 != 7) {
            System.out.println(num2 +"*"+num3 +"= " + num3*num2);

        } else if (num1 != 7 && num2 == 7 && num3 != 7) {
            System.out.println(num3);
        }

        else if(num1 !=7 && num2 != 7 && num3 == 7){
            System.out.println("-1");
        }

    }
}
