import java.util.Scanner;

public class PowerCalculator {

    // Method to calculate base^exponent
    public static double power(double base, int exponent) {
        double result = 1;

        // Positive exponent
        if (exponent > 0) {
            for (int i = 1; i <= exponent; i++) {
                result *= base;
            }
        }
        // Negative exponent (example: 2^-3 = 1/8)
        else if (exponent < 0) {
            for (int i = 1; i <= -exponent; i++) {
                result *= base;
            }
            result = 1 / result;
        }
        // Exponent = 0 → result is always 1
        else {
            result = 1;
        }

        return result;
    }

    // Main method
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Power Calculation Program (Using Methods)");
        System.out.print("Enter the base number: ");
        double base = input.nextDouble();

        System.out.print("Enter the exponent (integer): ");
        int exponent = input.nextInt();

        double result = power(base, exponent);

        System.out.println(base + "^" + exponent + " = " + result);

        input.close();
    }
}
