package classes;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

public class Main {
    // Main class for user interaction with CRUD operations
    public static void main(String[] args) {
        StudentOperations operations = new StudentOperations();
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        while (choice != 5) {
            try {
                // Menu of options
                System.out.println("Student Database Options");
                System.out.println("1. View all students");
                System.out.println("2. Update email");
                System.out.println("3. Delete student");
                System.out.println("4. Add student");
                System.out.println("5. Exit");
                System.out.print("Choose an option (1-5): ");

                choice = scanner.nextInt();
                scanner.nextLine();

                // Get all students in table
                if (choice == 1) {
                    List<Student> students = operations.getAllStudents();
                    if (students.isEmpty()) {
                        System.out.println("No students found in database");
                    } else {
                        students.forEach(System.out::println);
                    }
                    // Update specific student's email
                } else if (choice == 2) {
                    System.out.print("Enter student ID to update: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter new email: ");
                    String newEmail = scanner.nextLine();

                    operations.updateStudentEmail(id, newEmail);
                    // Delete student from table
                } else if (choice == 3) {
                    System.out.print("Enter student ID to delete: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    operations.deleteStudentId(id);
                    // Add new student to table
                } else if (choice == 4) {
                    System.out.print("Enter first name to add: ");
                    String firstName = scanner.nextLine();

                    System.out.print("Enter last name to add: ");
                    String lastName = scanner.nextLine();

                    System.out.print("Enter email to add: ");
                    String email = scanner.nextLine();

                    System.out.print("Enter date to add: ");
                    String date = scanner.nextLine();

                    operations.addStudent(firstName, lastName, email, Date.valueOf(date));
                    // Exit menu
                } else if (choice == 5) {
                    System.out.print("Exiting...");
                } else {
                    System.out.print("Please pick an option between 1-5.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid date format. Please use yyyy-mm-dd.");
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }
        scanner.close();
    }
}