package Collection_Framework.ArrayList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CopyTwoArray {
    public static void main(String[] args) {

        List<Integer> list1 = new ArrayList<>( Arrays.asList(2,4,6,8,10,12,14,16,18,20));

        List<Integer> list2 =  Arrays.asList(3,6,9,12,15,18,21,24,27,30);

        list1.addAll(list2);
        System.out.println(list1);
    }
}
