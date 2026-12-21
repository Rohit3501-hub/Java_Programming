package Collection_Frameworks;


import java.util.HashMap;

public class HashMapDemo {
    public static void main(String[] args) {

        //HashMapDemo<Integer, String> map = new HashMapDemo();
        HashMap<Integer, String> map = new HashMap<>();

        map.put(101,"Rohit");
        map.put(102,"Ajit");
        map.put(103, "Sujay");

        // List
        System.out.println("List :- "+ map);

        // List of the number .
        System.out.println("Value :- "+ map.get(102));

          // Exixting List
        System.out.println("List :- " +map);

        System.out.println("ContainKey :- "+map.containsKey(101));
        System.out.println("ContainValue:- "+map.containsValue("Ajit"));

        map.remove(102);
        System.out.println(map);


    }
}
