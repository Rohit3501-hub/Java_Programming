package Java8_program;


import java.util.Map;
import java.util.stream.Collectors;

public interface UsingCharacterStream {
    public static void main(String[] args) {
        String inputString = "Java Concept of the Day";
        Map<Character, Long> characterCountMap = inputString.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()));

        System.out.println(characterCountMap);
    }

}