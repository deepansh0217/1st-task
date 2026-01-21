import java.util.ArrayList;
import java.util.Scanner;

class Studentt {
    String name;
    double grade;

    Studentt(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }
}

public class StudentGradeTracker {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Studentt> students = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n--- Student Grade Tracker ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Summary Report");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
           scanner.nextLine();  // clear buffer

            switch (choice) {
                case 1:
                    System.out.print("Enter student name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter student grade: ");
                    double grade = scanner.nextDouble();

                    students.add(new Studentt(name, grade));
                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No student data available.");
                    } else {
                        displayReport(students);
                    }
                    break;

                case 3:
                    System.out.println("Exiting program. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 3);

        scanner.close();
    }

    private static void displayReport(ArrayList<Studentt> students) {
        double total = 0;
        double highest = students.get(0).grade;
        double lowest = students.get(0).grade;

        System.out.println("\n--- Student Summary Report ---");
        System.out.println("Name\t\tGrade");

        for (Studentt s : students) {
            System.out.println(s.name + "\t\t" + s.grade);
            total += s.grade;

            if (s.grade > highest) highest = s.grade;
            if (s.grade < lowest) lowest = s.grade;
        }

        double average = total / students.size();

        System.out.println("\nAverage Grade: " + average);
        System.out.println("Highest Grade: " + highest);
        System.out.println("Lowest Grade: " + lowest);
    }
}
