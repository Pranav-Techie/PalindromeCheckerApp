import java.util.Scanner;

public class UseCase2PalindromeChecker {

    public static void main(String[] args) {

        // Create Scanner object to take user input
        Scanner scanner = new Scanner(System.in);

        // Ask user to enter text
        System.out.print("Enter text: ");
        String input = scanner.nextLine();

        // Reverse the string
        String reversed = "";
        for (int i = input.length() - 1; i >= 0; i--) {
            reversed = reversed + input.charAt(i);
        }

        // Check palindrome using if-else
        if (input.equals(reversed)) {
            System.out.println("true");
        } else {
            System.out.println("false");
        }

        scanner.close();
    }
}