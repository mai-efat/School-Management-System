package dao;

import database.DBConnection;
import java.sql.*;

public class TeacherDAO {

    // Create
    public void addTeacher(String name, String specialization) {
        String sql = "INSERT INTO teachers (name, specialization) VALUES (?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, specialization);
            ps.executeUpdate();
            System.out.println("Teacher added successfully");

        } catch (SQLException e) {
            System.out.println("Teacher delete faild");
        }
    }

    // Read
    public void viewTeachers() {
        String sql = "SELECT * FROM teachers";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " - " +
                        rs.getString("name") + " - " +
                        rs.getString("specialization")
                );
            }

        } catch (SQLException e) {
            System.out.println("Teacher view faild");
        }
    }
}
