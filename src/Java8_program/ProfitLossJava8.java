package Java8_program;

public class ProfitLossJava8 {
    @FunctionalInterface
    public interface profitLoss {
        void check(int num1, int num2);
    }

    static void main(String[] args) {
        profitLoss profit = (num1, num2) -> {
            if (num1 < num2) {
                System.out.println("Profit");
            } else if (num1 > num2) {
                System.out.println("Loss");
                System.out.println("==============================");
            } else {
                System.out.println("No PROFIT NO LOSS ");
            }
        };

        profit.check(20, 30);
        profit.check(20, 20);
        profit.check(30, 20);

    }
}
