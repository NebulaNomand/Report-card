import java.util.Scanner;

public class ReportCardGenerator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input Student Details
        System.out.println("--- Enter Student Details ---");
        System.out.print("Enter Student Name: ");
        String studentName = scanner.nextLine();
        System.out.print("Enter Student ID: ");
        String studentId = scanner.nextLine();
        System.out.print("Enter Semester: ");
        int semester = scanner.nextInt();
        
        System.out.print("Enter number of subjects: ");
        int numSubjects = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        String[] subjects = new String[numSubjects];
        double[] marks = new double[numSubjects];
        double totalMarks = 0;

        // Input Subject Details
        for (int i = 0; i < numSubjects; i++) {
            System.out.print("Enter name for Subject " + (i + 1) + ": ");
            subjects[i] = scanner.nextLine();
            System.out.print("Enter marks for " + subjects[i] + " (out of 100): ");
            marks[i] = scanner.nextDouble();
            scanner.nextLine(); // Consume newline
            totalMarks += marks[i];
        }

        double average = totalMarks / numSubjects;
        String grade = calculateGrade(average);

        // Display Report Card
        System.out.println("\n--------------------------------------------");
        System.out.println("           SEMESTER REPORT CARD             ");
        System.out.println("--------------------------------------------");
        System.out.printf("Student Name : %-20s\n", studentName);
        System.out.printf("Student ID   : %-20s\n", studentId);
        System.out.printf("Semester     : %-20d\n", semester);
        System.out.println("--------------------------------------------");
        System.out.printf("%-25s | %-10s\n", "Subject", "Marks");
        System.out.println("--------------------------------------------");

        for (int i = 0; i < numSubjects; i++) {
            System.out.printf("%-25s | %-10.2f\n", subjects[i], marks[i]);
        }

        System.out.println("--------------------------------------------");
        System.out.printf("Total Marks  : %-10.2f\n", totalMarks);
        System.out.printf("Average Percentage: %-10.2f%%\n", average);
        System.out.printf("Final Grade  : %-10s\n", grade);
        System.out.println("--------------------------------------------");
        
        scanner.close();
    }

    // Logic to determine grade based on average
    public static String calculateGrade(double avg) {
        if (avg >= 90) return "A+ (Excellent)";
        else if (avg >= 80) return "A (Very Good)";
        else if (avg >= 70) return "B (Good)";
        else if (avg >= 60) return "C (Satisfactory)";
        else if (avg >= 50) return "D (Pass)";
        else return "F (Fail)";
    }
}