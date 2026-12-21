package Collection_Frameworks;

import java.util.Iterator;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {


        TreeSet<Items> itemsTreeSet = new TreeSet<>();

        itemsTreeSet.add(new Items(101, "Laptop",45000));
        itemsTreeSet.add(new Items(102, "Mobile", 24000));
        itemsTreeSet.add(new Items(104,"Monitor", 15000));

        for(Items item : itemsTreeSet){
            System.out.println(item);
        }
    }
}
