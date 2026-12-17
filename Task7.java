import java.util.Scanner;

public class Task7 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter first number:");
        int num1 = scanner.nextInt();

        System.out.println("Enter second number:");
        int num2 = scanner.nextInt();

        System.out.println("The sum of %d and %d is : %d".formatted(num1, num2, addNumbers(num1, num2)));
        System.out.println("The difference between %d and %d is : %d".formatted(num1, num2, subtractNumbers(num1, num2)));
        System.out.println("The product of %d and %d is : %d".formatted(num1, num2, multiplyNumbers(num1, num2)));
        System.out.println("The quotient of %d and %d is : %d".formatted(num1, num2, divideNumbers(num1, num2)));

        scanner.close();
    }

    static int addNumbers(int num1, int num2) {
        return num1 + num2;
    }

    static int subtractNumbers(int num1, int num2) {
        return num1 - num2;   
    }

    static int multiplyNumbers(int num1, int num2) {
        return num1 * num2;   
    }

    static int divideNumbers(int num1, int num2) {
        return num1 / num2;   
    }

}