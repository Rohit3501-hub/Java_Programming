package Java8_program;

import java.util.ArrayList;
import java.util.List;

public class DuplicateStream {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("java");
        list.add("Python");
        list.add("C++");
        list.add("JavaScript");
        list.add("Python");
        list.add("C++");
        list.add("java");
        list.add("C#");
        list.add("Python");

        list.stream().distinct().forEach(System.out::println);
    }
}
