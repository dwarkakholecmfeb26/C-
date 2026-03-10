import java.util.Scanner;

public class SumFromOneToN {

    // Method to calculate sum from 1 to N
    public static int calculateSum(int N) {

        int sum = 0;

        for (int i = 1; i <= N; i++) {
            sum += i;   // sum = sum + i
        }

        return sum;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Taking user input
        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        // Calling the method
        int result = calculateSum(number);

        System.out.println("The sum of numbers from 1 to " + number + " is " + result);

        sc.close();
    }
}