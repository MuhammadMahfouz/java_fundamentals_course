package decision_structure;

import java.util.Scanner;

public class GradeMessage_SwitchExpression {
    public static void main(String[] args) {
        System.out.println("Enter Your Letter Grade: ");
        Scanner scanner = new Scanner(System.in);
        String grade = scanner.next();
        scanner.close();

        // In Switch Expression we don't need to use break statement
        // because there's no fall through
        // It allows direct assignment of a value to a variable, unlike switch which is
        // used to execute code based on conditions.
        String message = switch (grade){
            // We can andle multiple cases with the same output in switch expression
            case "A", "B" -> "Excellent Job!";

            // When using multiple statements in switch expression case
            // The final statement must be "yield" statement that returns a value.
            case "C" -> {
                System.out.println();
                yield "Good Job!";
            }

            case "D" -> "You need to work harder!";

            case "F" -> "You'll miss the graduation party!";

            default -> "Oops! Error! Please Enter The Supported Grade Letter.";
        };

        System.out.println(message);

    }
}