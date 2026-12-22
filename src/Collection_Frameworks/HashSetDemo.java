package Collection_Frameworks;
import java.util.HashSet;


public class HashSetDemo<E> {
    public static void main(String[] args) {
        HashSet<Employee> hashSet = new HashSet<>();
        hashSet.add(new Employee("Rohit",101,15000));
        hashSet.add(new Employee("Noor", 102,23000));
        hashSet.add(new Employee("Ajeet",103, 15000));

        System.out.println(hashSet);
    }
}
