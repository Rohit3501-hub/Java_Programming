
import java.util.Arrays;
import java.util.List;

public interface greaterthan50 {
    void  greater(int n);
}

static void main(String[] args) {
    List<Integer> numbers = Arrays.asList(10,60,40,80,20,90);
    numbers.stream()
            .filter(n-> (n > 50))
            .forEach(System.out::println);
}