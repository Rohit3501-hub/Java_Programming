package Java8_program;

public interface Calculator {
    void check(int a, int b);
}

class main {
    public static void main(String[] args) {

        Calculator add = (a, b) ->
                System.out.println("Addition :- " + (a + b));

        Calculator sub = (a, b) ->
                System.out.println("Subtration :- " + (a - b));
        Calculator multi = (a, b) ->
                System.out.println("Multiply :- " + (a * b));

        Calculator div = (a, b) ->
                System.out.println("Divide :- " + (a / b));

        add.check(10, 20);
        sub.check(30, 20);
        multi.check(2, 4);
        div.check(25, 5);
    }
}
