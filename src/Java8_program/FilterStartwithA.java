package Java8_program;

import java.util.Arrays;
import java.util.List;

@FunctionalInterface
interface filterstartwitha {
    void character(char ch);
}

public class FilterStartwithA {
    public static void main(String[] args) {

        List<String> names = Arrays.asList("Amit", "Sujay", "Rohit", "Ajay", "Ankit", "Arun");

        names.stream().filter(name -> name.startsWith("A")).forEach(System.out::println);
    }
}
