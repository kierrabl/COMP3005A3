package classes;

import java.sql.Date;

// Student class (the entity our database table students is based on)
public class Student {

    private int studentId;
    private String firstName;
    private String lastName;
    private String email;
    private Date enrollmentDate;

    // Constructor
    public Student(int studentId, String firstName, String lastName, String email, Date enrollmentDate) {
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.enrollmentDate = enrollmentDate;
    }

    // toString for printing a student to screen
    public String toString() {
        return "ID: " + studentId + ", Name: " + firstName + " " + lastName + ", Email: " + email + ", Enrollment Date: " + enrollmentDate;
    }
}