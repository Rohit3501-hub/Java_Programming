package Java8_program;


import java.util.ArrayList;
/*import java.util.Arrays;*/
import java.util.List;


public class test {
    public static void main(String[] args) {

        List<StreamDemo> employeeList = new ArrayList<>();
        employeeList.add(new StreamDemo(101, "Emma", 15000, "IT"));
        employeeList.add(new StreamDemo(102, "jackobs", 12000, "HR"));
        employeeList.add(new StreamDemo(103, "Robert", 9000, "Sales"));
        employeeList.add(new StreamDemo(104, "Bean", 16000, "IT"));

        //for (StreamDemo emp : employeeList)

                  employeeList.stream()
                    .filter(e -> e.getSalary() >= 10000)
                          .skip(1)
                    .map(e -> e.getName())
                   .forEach(name  -> System.out.println(name));


    }



//
//        List<Integer> list = Arrays.asList(60,20,30,40,50,10);
//
//        list.stream()
//                .sorted()
//                .forEach(e-> System.out.println(e));



//
//        employeeList.stream()
//                .sorted((e1,e2)-> Double.compare(e1.getSalary() ,
//                                                              e2.getSalary()))
//                .forEach(e-> System.out.println(e));




    }




















