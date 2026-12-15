package Array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AverageArray {
    public static void main(String[] args) {
//        int[] average = { 10,20,30,40,50,60,70,80,90};

        List<Integer> list = Arrays.asList(10,20,30,40,50,60);

        double average =list.stream()
                .mapToInt(n->n)
                .average()
                .orElse(0.0);
        System.out.println(average);
    }
}
