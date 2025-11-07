package classes;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// Class for CRUD Student operations
public class StudentOperations {

    // Function that returns a list of all students in the database
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String getSQL = "SELECT * FROM students";
        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet results = statement.executeQuery(getSQL)) {
            // Add the information for each student into the students list
            while (results.next()) {
                students.add(new Student(
                        results.getInt("student_id"),
                        results.getString("first_name"),
                        results.getString("last_name"),
                        results.getString("email"),
                        results.getDate("enrollment_date")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } return students;
    }

    // Function that allows for the addition of a new student into the database
    public void addStudent(String firstName, String lastName, String email, Date enrollmentDate) {
        String insertSQL = "INSERT INTO students (first_name, last_name, email, enrollment_date) VALUES (?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(insertSQL)) {
            preparedStatement.setString(1, firstName);
            preparedStatement.setString(2, lastName);
            preparedStatement.setString(3, email);
            preparedStatement.setDate(4, enrollmentDate);
            preparedStatement.executeUpdate();
            System.out.println("Data inserted using PreparedStatement.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Function that allows for updating an existing student by their student id with a new email
    public void updateStudentEmail(int studentId, String newEmail) {
        String updateSQL = "UPDATE students SET email = ? WHERE student_id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(updateSQL)) {
            preparedStatement.setString(1, newEmail);
            preparedStatement.setInt(2, studentId);
            preparedStatement.executeUpdate();
            System.out.println("Data updated using PreparedStatement.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Function that allows for deleting an existing student by their student id
    public void deleteStudentId(int studentId) {
        String deleteSQL = "DELETE FROM students WHERE student_id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(deleteSQL)) {
            preparedStatement.setInt(1, studentId);
            preparedStatement.executeUpdate();
            System.out.println("Data deleted using PreparedStatement.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}