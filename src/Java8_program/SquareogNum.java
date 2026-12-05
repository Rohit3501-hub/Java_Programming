
@FunctionalInterface
public interface Square {
    void check(int n );

}

public static void main(String[] args) {

     Square square =(n)->
             System.out.println(n*n);

     square.check(6);
     square.check(5);
     square.check(10);

}
