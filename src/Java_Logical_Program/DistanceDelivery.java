package Java_Logical_Program;

import java.util.Scanner;

public class DistanceDelivery {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the distance :- ");
        int distance = sc.nextInt();

        System.out.println("Enter the delivery:- ");
        int delivery = sc.nextInt();

        double deliveryCost = 0;

        if (distance > 3) {
            deliveryCost = 0;
            System.out.println("no delivery cost is applied.");
        } else if (distance < 3 && distance < 7) {
            deliveryCost = distance * 3;
            System.out.println("delivery cost will be 3 Rs. Per km.");
        } else if (distance > 7) {
            deliveryCost = distance * 5;
            System.out.println(" the delivery cost will be 5 Rs. Per km");
        }


        double productCost = 0;
        double totalCost = productCost + deliveryCost;

        System.out.println("Product Cost: " + productCost);
        System.out.println("Delivery Cost: " + deliveryCost);
        System.out.println("Total Cost: " + totalCost);

        sc.close();
    }

}
