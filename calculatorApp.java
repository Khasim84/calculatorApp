
import java.util.Scanner;

class calculatorApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int a = sc.nextInt();

        System.out.println("Enter b number:");
        int b = sc.nextInt();

        System.out.println("Enter character (+,-,*,/):");
        char ch = sc.next().charAt(0);

        if (ch == '+')
            System.out.println("Addition: " + (a + b));

        else if (ch == '-')
            System.out.println("Subtraction: " + (a - b));

        else if (ch == '*')
            System.out.println("Multiplication: " + (a * b));

        else if (ch == '/') {
            if (b != 0)
                System.out.println("Division: " + (a / b));
            else
                System.out.println("Division by zero not allowed");
        }

        else
            System.out.println("Invalid operator");

        sc.close();
    }
}
