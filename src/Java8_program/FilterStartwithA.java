import java.util.Arrays;
import java.util.List;

@FunctionalInterface
public interface filterStartwithA {
    void character(char ch);

}

static void main(String[] args) {
    List<String> names = Arrays.asList("Amit", "Sujay", "Rohit", "Ajay", "Ankit","Arun");
    names.stream()
            .filter(cha -> cha.startsWith("A"))
            .forEach(System.out::println);


}
