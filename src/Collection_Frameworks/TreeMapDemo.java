package Collection_Frameworks;

import java.util.TreeMap;
import java.util.TreeSet;

public class TreeMapDemo {
    public static void main(String[] args) {

        TreeMap<Integer, String> treeMap = new TreeMap<>();
        treeMap.put(50,"Ajay");
        treeMap.put(40,"Sujay");
        treeMap.put(30,"Rohit");
        treeMap.put(20,"Noor");
        treeMap.put(10,"Rahul");

        System.out.println("\n"+treeMap);

        System.out.println(treeMap.lastEntry());
        System.out.println(treeMap.firstEntry());
    }
}
