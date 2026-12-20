
package com.codomax.studentmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

public class StudentDAO {

    public void addStudent(Student student) {

        String sql = "INSERT INTO students (name, email, course, marks) VALUES (?, ?, ?, ?)";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getCourse());
            ps.setDouble(4, student.getMarks());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student added successfully!");
            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    

public void viewStudents() {

    String sql = "SELECT * FROM students";

    try {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        System.out.println("\n--- Student Records ---");

        while (rs.next()) {

            System.out.println("ID: " + rs.getInt("id"));
            System.out.println("Name: " + rs.getString("name"));
            System.out.println("Email: " + rs.getString("email"));
            System.out.println("Course: " + rs.getString("course"));
            System.out.println("Marks: " + rs.getDouble("marks"));

            System.out.println("----------------------");
        }

        rs.close();
        ps.close();
        con.close();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}


public void searchStudent(int id) {

    String sql = "SELECT * FROM students WHERE id = ?";

    try {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            System.out.println("\n--- Student Found ---");
            System.out.println("ID: " + rs.getInt("id"));
            System.out.println("Name: " + rs.getString("name"));
            System.out.println("Email: " + rs.getString("email"));
            System.out.println("Course: " + rs.getString("course"));
            System.out.println("Marks: " + rs.getDouble("marks"));

        } else {
            System.out.println("Student not found!");
        }

        rs.close();
        ps.close();
        con.close();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}


public void updateStudent(int id, String email,String course, double marks) {

    String sql = "UPDATE students SET email = ?, course = ?, marks = ? WHERE id = ?";

    try {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, email);
        ps.setString(2, course);
        ps.setDouble(3, marks);
        ps.setInt(4, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Student not found!");
        }

        ps.close();
        con.close();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}


public void deleteStudent(int id) {

    String sql = "DELETE FROM students WHERE id = ?";

    try {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found!");
        }

        ps.close();
        con.close();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}


}
