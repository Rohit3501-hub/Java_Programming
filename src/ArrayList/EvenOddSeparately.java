package ArrayList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class EvenOddSeparately {

    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(10, 20, 14, 7, 3, 2, 9, 15, 7,6);
        List<Integer> evenNumbers = list.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());


        List<Integer> oddNumber = list.stream()
                .filter(n->n%2!=0)
                .collect(Collectors.toList());

        System.out.println("Even Number :- "+ evenNumbers);
        System.out.println("Odd Number :-" +oddNumber);
    }

}
