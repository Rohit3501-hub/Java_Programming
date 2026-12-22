package Collection_Frameworks;

import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();

        queue.add(10);
        queue.add(20);
        queue.add(50);
        queue.add(40);
        queue.add(30);
        queue.add(10);

// Queue list
        System.out.println("Queue:- "+queue);
//Retrive head without removing
        System.out.println("Poll:- " +queue.peek());

        System.out.println("Queue:- "+queue.poll());

        //After remove
        System.out.println("After Remove :- "+queue);

        System.out.println("Element :- "+queue.element());
    }

}
