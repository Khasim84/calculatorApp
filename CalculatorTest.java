
class CalculatorTest {

    public static void main(String[] args) {

        // Test 1: Addition
        if (calculatorApp.calculate(10, 5, 2, 1, '+') != 19)
            throw new RuntimeException("Addition test failed");

        // Test 2: Subtraction
        if (calculatorApp.calculate(10, 5, 2, 1, '-') != 2)
            throw new RuntimeException("Subtraction test failed");

        // Test 3: Multiplication
        if (calculatorApp.calculate(2, 3, 4, 5, '*') != 120)
            throw new RuntimeException("Multiplication test failed");

        // Test 4: Division
        if (calculatorApp.calculate(100, 2, 5, 2, '/') != 5)
            throw new RuntimeException("Division test failed");

        // Test 5: Division by zero
        try {
            calculatorApp.calculate(10, 0, 2, 1, '/');
            throw new RuntimeException("Division by zero test failed");
        }
        catch (ArithmeticException e) {
            System.out.println("Division by zero test passed");
        }

        System.out.println("All tests passed!");
    }
}
