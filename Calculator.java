import java.util.Scanner;

public class Calculator {
    static void main(String[] args) {
        Scanner number = new Scanner(System.in);
        System.out.println("Enter first number");
        double a = number.nextDouble();
        System.out.println("Enter second number");
        double b = number.nextDouble();
        System.out.println("Enter operator(+,-,*,/");
        char op = number.next().charAt(0);
        switch (op) {
            case '+':
                System.out.println("Result= " + (a + b));
                break;
            case '-':
                System.out.println("Result= " + (a - b));
                break;
            case '*':
                System.out.println("Result= "+(a*b));
                break;
            case '/':
                if (b!=0)
                System.out.println("Result= "+(a/b));
                else ;
                System.out.println("Cannot divide by zero");
                break;
            default:
                System.out.println("Invalid operator");

        }
    }
}