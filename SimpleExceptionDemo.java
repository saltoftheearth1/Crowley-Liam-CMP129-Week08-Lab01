public class SimpleExceptionDemo {
    public static void safeDivide(int numerator, int denominator) {
        System.out.println("Attempting to divide " + numerator + " by " + denominator);

        // try dividing the two numbers
        try {
            int result = numerator / denominator;
            System.out.println("Result: " + result);
        }
        // handle division by zero
        catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        }
        // runs whether the division works or not
        finally {
            System.out.println("Division operation is complete.");
        }
    }

    public static void main(String[] args) {
        safeDivide(20, 4);
        System.out.println();
        safeDivide(15, 0);
        System.out.println();
        safeDivide(-30, 5);
    }
}