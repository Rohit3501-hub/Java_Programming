package Collection_Frameworks;

import javax.swing.*;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class HashsetExam {

    public static void main(String[] args) {

        Set<Integer> hs = new HashSet<>();
        Set<Integer> lhs = new LinkedHashSet<>();
        Set<Integer> ths = new TreeSet<>();


        // HashSetDemo List.
        hs.add(10);
        hs.add(30);
        hs.add(20);
        hs.add(50);
        hs.add(10);


        //LinkedHashSet List.

        lhs.add(10);
        lhs.add(30);
        lhs.add(20);
        lhs.add(50);
        lhs.add(10);


        // TreeSet List .

        ths.add(10);
        ths.add(30);
        ths.add(20);
        ths.add(50);
        ths.add(10);
        ths.add(40);




        System.out.println("HashSetDemo :- " + hs);
        System.out.println("Linked HashSetDemo :- "+ lhs);
        System.out.println("TreeSet :- " +ths);





    }
}
