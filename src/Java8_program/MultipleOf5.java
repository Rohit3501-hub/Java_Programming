package Java8_program;

import java.lang.Integer;
import java.util.Arrays;
import java.util.List;

public interface MultipleOf5 {
    public static void main(String[] args) {
        List<Integer> integerList = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);
        integerList.stream()
                .filter((i -> i % 5 == 0))
                .forEach(System.out::println);
    }
}
