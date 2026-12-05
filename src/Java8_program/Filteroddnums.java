

import java.util.Arrays;
import java.util.List;

@FunctionalInterface
public interface Filteroddnum {
    void odd(int n);
}

    public void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7);
        numbers.stream()
                .filter(n-> n % 2 !=0)
                .forEach(System.out::println);


    }
