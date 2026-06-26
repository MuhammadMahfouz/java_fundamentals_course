package decision_structure;

import java.util.Scanner;

public class GradeMessage {
    public static void main(String[] args) {
        System.out.println("Enter Your Letter Grade: ");
        Scanner scanner = new Scanner(System.in);
        String grade = scanner.next();
        scanner.close();

        String message;

        switch (grade){
            case "A":
                message = "Excellent Job!";
                break;

            case "B":
                message = "Great Job!";
                break;

            case "c":
                message = "Good Job!";
                break;

            case "D":
                message = "You need to work harder!";
                break;

            case "F":
                message = "You'll miss the graduation party!";
                break;

            default:
                message = "Oops! Error! Please Enter The Supported Grade Letter.";
                break;
        }
        System.out.println(message);

    }
}
