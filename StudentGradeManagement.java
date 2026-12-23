
import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ArrayLists to store student names and marks
        ArrayList<String> names = new ArrayList<>();
        ArrayList<Double> marks = new ArrayList<>();

        System.out.println("==================================");
        System.out.println("   STUDENT GRADE MANAGEMENT SYSTEM");
        System.out.println("==================================");

        // Enter number of students
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        if (n <= 0) {
            System.out.println("Number of students must be positive.");
            sc.close();
            return;
        }

        // Input student details
        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter details of Student " + (i + 1));

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            double mark;

            // Validate marks
            while (true) {
                System.out.print("Enter marks (0-100): ");

                if (sc.hasNextDouble()) {
                    mark = sc.nextDouble();
                    sc.nextLine();

                    if (mark >= 0 && mark <= 100) {
                        break;
                    } else {
                        System.out.println(
                            "Invalid marks! Enter marks between 0 and 100."
                        );
                    }

                } else {
                    System.out.println("Please enter a valid number.");
                    sc.nextLine();
                }
            }

            // Store student details
            names.add(name);
            marks.add(mark);
        }

        // Variables for calculations
        double total = 0;
        double highest = marks.get(0);
        double lowest = marks.get(0);

        String highestStudent = names.get(0);
        String lowestStudent = names.get(0);

        // Calculate total, highest and lowest marks
        for (int i = 0; i < n; i++) {

            double m = marks.get(i);

            total += m;

            if (m > highest) {
                highest = m;
                highestStudent = names.get(i);
            }

            if (m < lowest) {
                lowest = m;
                lowestStudent = names.get(i);
            }
        }

        // Calculate average
        double average = total / n;

        // Display report
        System.out.println("\n==================================");
        System.out.println("       STUDENT SUMMARY REPORT");
        System.out.println("==================================");

        System.out.printf("%-20s %-10s%n", "Student Name", "Marks");

        System.out.println("----------------------------------");

        for (int i = 0; i < n; i++) {
            System.out.printf(
                "%-20s %-10.2f%n",
                names.get(i),
                marks.get(i)
            );
        }

        System.out.println("----------------------------------");

        System.out.printf("Total Marks     : %.2f%n", total);
        System.out.printf("Average Marks   : %.2f%n", average);

        System.out.println("Highest Marks   : " + highest);
        System.out.println("Highest Student : " + highestStudent);

        System.out.println("Lowest Marks    : " + lowest);
        System.out.println("Lowest Student  : " + lowestStudent);

        System.out.println("==================================");
        System.out.println("       REPORT COMPLETED");
        System.out.println("==================================");

        sc.close();
    }
}
