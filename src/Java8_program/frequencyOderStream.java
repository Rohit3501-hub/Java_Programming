package Java8_program;

import java.text.Collator;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public interface frequencyOderStream {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Pen", "Pencil", "Eraser", "Note book", "Pen", "Pencil");
        Map<String, Long> frequencyMap = list.stream()
                .collect(Collectors.groupingBy(s -> s, Collectors.counting()));
        System.out.println(frequencyMap);

    }
}
