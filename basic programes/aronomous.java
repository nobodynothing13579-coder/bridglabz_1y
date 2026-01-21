import java.util.Scanner;  // Step 1: Import Scanner

public class UserInputExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);  // Step 2: Create Scanner object

        // Step 3: Take different types of input
        System.out.print("Enter your name: ");
        String name = sc.nextLine();  // Reads a line of text

        System.out.print("Enter your age: ");
        int age = sc.nextInt();  // Reads an integer

        System.out.print("Enter your marks: ");
        double marks = sc.nextDouble();  // Reads a decimal number

        // Step 4: Display the input
        System.out.println("Hello " + name + ", you are " + age + " years old and scored " + marks + " marks.");

        sc.close();  // Step 5: Close Scanner
    }
}