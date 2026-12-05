package Pattern;

public class pascalTriangle {
    public static void main(String[] args) {
         int n = 4;
        for (int i = 0; i <= n - 1; i++) {
            for (int j = 0; j <= i; j++) {
                for (int k = 0; k <= n - i - 1; k++) {
                    System.out.print(" * "+ j);
                }

                System.out.println();
            }

        }
    }
}