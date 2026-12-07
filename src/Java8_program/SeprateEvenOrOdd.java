
package Java8_program;

import java.lang.Integer;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class SeprateEvenOrOdd {

    public static void main(String[] args) {

        List<Integer> listOfIntegers = Arrays.asList(71, 18, 42, 21, 67, 32, 95, 14, 56, 87);

        Map<Boolean, List<Integer>> evenoddnumbers =
                listOfIntegers.stream()
                        .collect(Collectors.partitioningBy(num -> num % 2 == 0));

        Set<Map.Entry<Boolean, List<Integer>>> entrySet =
                evenoddnumbers.entrySet();

        for (Map.Entry<Boolean, List<Integer>> entry : entrySet) {

            if (entry.getKey()) {
                System.out.println("Even Numbers: " + entry.getValue());
            } else {
                System.out.println("Odd Numbers: " + entry.getValue());
            }
        }
    }
}
