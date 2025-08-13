import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Student Grade Calculator ===");

        // Get number of subjects
        System.out.print("Enter the number of subjects: ");
        int subjectCount;
        while (true) {
            if (scanner.hasNextInt()) {
                subjectCount = scanner.nextInt();
                if (subjectCount > 0) {
                    break;
                }
            }
            System.out.print("Invalid input. Enter a positive number: ");
            scanner.next(); // clear wrong input
        }

        double totalMarks = 0;

        // Loop for each subject
        for (int i = 1; i <= subjectCount; i++) {
            double marks;
            while (true) {
                System.out.print("Enter marks for subject " + i + " (out of 100): ");
                if (scanner.hasNextDouble()) {
                    marks = scanner.nextDouble();
                    if (marks >= 0 && marks <= 100) {
                        break;
                    }
                }
                System.out.println("Invalid marks. Please enter a number between 0 and 100.");
                scanner.next(); // clear invalid input
            }
            totalMarks += marks;
        }

        // Calculate average percentage
        double averagePercentage = totalMarks / subjectCount;

        // Determine grade
        String grade;
        if (averagePercentage >= 90) {
            grade = "A+";
        } else if (averagePercentage >= 80) {
            grade = "A";
        } else if (averagePercentage >= 70) {
            grade = "B";
        } else if (averagePercentage >= 60) {
            grade = "C";
        } else if (averagePercentage >= 50) {
            grade = "D";
        } else {
            grade = "F";
        }

        // Display results
        System.out.println("\n=== Result Summary ===");
        System.out.println("Total Marks: " + totalMarks + " / " + (subjectCount * 100));
        System.out.println("Average Percentage: " + String.format("%.2f", averagePercentage) + "%");
        System.out.println("Grade: " + grade);

        scanner.close();
    }
}
