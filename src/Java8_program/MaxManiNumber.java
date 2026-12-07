package Java8_program;

import java.lang.Integer;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public interface MaxManiNumber {

    public static void main(String[] args) {

        List<Integer> integerList =
                Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);

        int max = integerList.stream()
                .max(Comparator.naturalOrder())
                .get();

        System.out.println("Maximum :-" + max);

        int min = integerList.stream()
                .min(Comparator.naturalOrder())
                .get();

        System.out.println("Minimum :- " + min);
    }
}