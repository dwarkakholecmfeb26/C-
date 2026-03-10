import java.util.Scanner;

public class PositiveNumber {

    // Method to ask for a positive number
    public static void askForPositiveNumber() {

        Scanner sc = new Scanner(System.in);
        int number;

        do {
            System.out.print("Enter a positive number: ");
            number = sc.nextInt();
        } while (number <= 0);   // Repeat if number is 0 or negative

        System.out.println("You entered a positive number: " + number);

        sc.close();
    }

    public static void main(String[] args) {
        askForPositiveNumber();
    }
}