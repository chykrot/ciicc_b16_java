import java.util.Scanner;

class Task5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter first number:");
        int num1 = scanner.nextInt();

        System.out.println("Enter second number:");
        int num2 = scanner.nextInt();

        System.out.println("Enter third number:");
        int num3 = scanner.nextInt();

        if (num1 == num2 && num2 == num3) {
            System.out.println("All numbers are equal");
        } else {
            System.out.println("The largest number is: " + getLargestNumber(num1, num2, num3));
        }
        
        scanner.close();

    }

    static int getLargestNumber(int... nums) {
        int largest = nums[0];

        if (nums[1] > largest) {
            largest = nums[1];
        }
        if (nums[2] > largest) {
            largest = nums[2];
        }

        return largest;
    }
}