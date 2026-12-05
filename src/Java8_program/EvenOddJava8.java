@FunctionalInterface
public interface EvenOdd {
    void check (int num);
}


public void main(String[] args) {
    EvenOdd even = (num) -> {
        if (num % 2 == 0) {
            System.out.println("Even Number =" + num);
        } else {
            System.out.println("Odd Number = " + num);
        }
    };
    even.check(10);
    even.check(21);
    even.check(9);
    even.check(6);
    even.check(5);
    even.check(12);

}
