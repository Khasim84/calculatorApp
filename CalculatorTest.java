
class CalculatorTest {

    public static void main(String[] args) {

        // Addition
        if (calculatorApp.calculate(10, 5, 2, 1, 2, '+') != 20)
            throw new RuntimeException("Addition test failed");

        // Subtraction
        if (calculatorApp.calculate(20, 5, 2, 1, 2, '-') != 10)
            throw new RuntimeException("Subtraction test failed");

        // Multiplication
        if (calculatorApp.calculate(1, 2, 3, 4, 5, '*') != 120)
            throw new RuntimeException("Multiplication test failed");

        // Division
        if (calculatorApp.calculate(120, 2, 3, 2, 1, '/') != 10)
            throw new RuntimeException("Division test failed");

        // Division by zero
        try {
            calculatorApp.calculate(10, 0, 2, 1, 1, '/');
            throw new RuntimeException("Division by zero test failed");
        }
        catch (ArithmeticException e) {
            System.out.println("Division by zero test passed");
        }

        System.out.println("All tests passed!");
    }
}
