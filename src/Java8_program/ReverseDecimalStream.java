package Java8_program;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public interface ReverseDecimalStream {
    static void main(String[] args) {
        List<Double> decimallist = Arrays.asList(12.45, 23.58, 17.13, 42.89, 33.78, 71.85, 56.98, 21.12);
        decimallist.stream()
                .sorted(Comparator.reverseOrder()).forEach(System.out::println);
    }
}
