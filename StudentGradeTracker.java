
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> studentNames = new ArrayList<>();
        ArrayList<Integer> studentMarks = new ArrayList<>();

        System.out.println("========== STUDENT GRADE TRACKER ==========");

        System.out.print("Enter Number of Students: ");
        int n = sc.nextInt();
        sc.nextLine();

        // Input Student Details
        for (int i = 0; i < n; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter Name : ");
            String name = sc.nextLine();

            System.out.print("Enter Marks : ");
            int marks = sc.nextInt();
            sc.nextLine();

            studentNames.add(name);
            studentMarks.add(marks);
        }

        // Calculate Total
        int total = 0;

        for (int mark : studentMarks) {
            total += mark;
        }

        double average = (double) total / studentMarks.size();

        int highest = Collections.max(studentMarks);
        int lowest = Collections.min(studentMarks);

        // Display Report
        System.out.println("\n========== STUDENT REPORT ==========");

        System.out.printf("%-15s %-10s %-10s\n",
                "Student Name", "Marks", "Grade");

        for (int i = 0; i < studentNames.size(); i++) {

            int marks = studentMarks.get(i);
            String grade;

            if (marks >= 90)
                grade = "A+";
            else if (marks >= 80)
                grade = "A";
            else if (marks >= 70)
                grade = "B";
            else if (marks >= 60)
                grade = "C";
            else if (marks >= 50)
                grade = "D";
            else
                grade = "F";

            System.out.printf("%-15s %-10d %-10s\n",
                    studentNames.get(i), marks, grade);
        }

        System.out.println("\n========== SUMMARY ==========");
        System.out.println("Average Marks : " + average);
        System.out.println("Highest Marks : " + highest);
        System.out.println("Lowest Marks  : " + lowest);

        sc.close();
    }
}

