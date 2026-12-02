
import java.util.Scanner;

class calculatorApp {

    static int calculate(int a, int b, int c, int d, int e, char ch) {

        if (ch == '+')
            return a + b + c + d + e;

        else if (ch == '-')
            return a - b - c - d - e;

        else if (ch == '*')
            return a * b * c * d * e;

        else if (ch == '/') {
            if (b == 0 || c == 0 || d == 0 || e == 0)
                throw new ArithmeticException("Division by zero");

            return a / b / c / d / e;
        }

        else
            throw new IllegalArgumentException("Invalid operator");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter five numbers:");

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        int e = sc.nextInt();

        System.out.println("Enter operator (+,-,*,/):");
        char ch = sc.next().charAt(0);

        try {
            int result = calculate(a, b, c, d, e, ch);
            System.out.println("Result: " + result);
        }
        catch (ArithmeticException | IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }

        sc.close();
    }
}
