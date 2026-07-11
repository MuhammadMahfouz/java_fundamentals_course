/*
 * Program: Loan Approval
 * Author: Muhammad Mahfouz
 * Date: June 27, 2026
 *
 * Description:
 * This program determines whether a loan applicant is approved
 * based on their annual income and credit score.
 *
 * Approval Criteria:
 * - Annual income must be at least $25,000.
 * - Credit score must be at least 700.
 * - Otherwise, the application is rejected.
 */

package methods;

import java.util.Scanner;

public class InstantCreditCheck {
    static int REQUIRED_SALARY = 25000;
    static int REQUIRED_CREDIT_SCORE = 700;
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        double salary = getSalary();
        int creditScore = getCreditScore();
        scanner.close();

        boolean qualified = isQualified(salary, creditScore);
        notifyUser(qualified);
    }

    private static void notifyUser(boolean qualified) {
        if (qualified) {
            System.out.println("You qualified");
        }  else {
            System.out.println("Sorry you are not qualified");
        }
    }

    public static boolean isQualified(double salary, int creditScore) {
        return (salary >= REQUIRED_SALARY && creditScore >= REQUIRED_CREDIT_SCORE);
    }

    public static double getSalary() {
        System.out.println("Enter Your Salary");
        double salary = scanner.nextDouble();
        return salary;
    }

    public static int getCreditScore() {
        System.out.println("Enter Your Credit Score");
        int creditScore = scanner.nextInt();
        return creditScore;
    }
}
