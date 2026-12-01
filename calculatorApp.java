
import java.util.Scanner;

class calculatorApp {

    // Calculation logic
    static int calculate(int a, int b, int c, int d, char ch) {

        if (ch == '+')
            return a + b + c + d;

        else if (ch == '-')
            return a - b - c - d;

        else if (ch == '*')
            return a * b * c * d;

        else if (ch == '/') {
            if (b == 0 || c == 0 || d == 0)
                throw new ArithmeticException("Division by zero");

            return a / b / c / d;
        }

        else
            throw new IllegalArgumentException("Invalid operator");
    }

    // User interaction
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter four numbers:");

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();

        System.out.println("Enter operator (+,-,*,/):");
        char ch = sc.next().charAt(0);

        try {
            int result = calculate(a, b, c, d, ch);
            System.out.println("Result: " + result);
        }
        catch (ArithmeticException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
