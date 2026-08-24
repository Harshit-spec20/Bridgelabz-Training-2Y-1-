package Arrays;

public class PowerCalculation {
    public static void main(String[] args) {
        long base = 2;
        int exponent = 10;
        long result = 1;

        while (exponent > 0) {
            if (exponent % 2 == 1) {
                result = result * base;
            }

            base = base * base;
            exponent = exponent / 2;
        }

        System.out.println("Power = " + result);
    }
}