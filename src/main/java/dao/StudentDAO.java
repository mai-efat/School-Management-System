package dao;

import database.DBConnection;
import java.sql.*;

public class StudentDAO {

    // Create
    public void addStudent(String name, String email, int age) {
        String sql = "INSERT INTO students (name, email, age) VALUES (?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setInt(3, age);
            ps.executeUpdate();
            System.out.println("Student added successfully");

        } catch (SQLException e) {
            System.out.println("Student added faild");
        }
    }

    // Read
    public void viewStudents() {
        String sql = "SELECT * FROM students";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " - " +
                        rs.getString("name") + " - " +
                        rs.getString("email") + " - " +
                        rs.getInt("age")
                );
            }

        } catch (SQLException e) {
              System.out.println("Student view faild");

        }
    }

    // Update
    public void updateStudent(int id, String newEmail, int newAge) {
        String sql = "UPDATE students SET email = ?, age = ? WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newEmail);
            ps.setInt(2, newAge);
            ps.setInt(3, id);
            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("Student updated successfully");

        } catch (SQLException e) {
            System.out.println("Student update faild");
        }
    }

    // Delete
    public void deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("Student deleted successfully");

        } catch (SQLException e) {
            System.out.println("Student delete faild");
        }
    }
}
