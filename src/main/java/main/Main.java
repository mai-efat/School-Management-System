package main;
import dao.StudentDAO;
import dao.TeacherDAO;


import java.sql.Connection;
import database.DBConnection;

public class Main {
    public static void main(String[] args) {
        Connection conn = DBConnection.getConnection();
        if (conn != null) {
        StudentDAO studentDAO = new StudentDAO();
        studentDAO.addStudent("Mai", "mai@gmail.com", 21);
        studentDAO.viewStudents();
        studentDAO.updateStudent(1, "mai_updated@gmail.com", 22);
        studentDAO.viewStudents();
        studentDAO.deleteStudent(1);

        // Teacher
        TeacherDAO teacherDAO = new TeacherDAO();
        teacherDAO.addTeacher("Mr Ahmed", "Math");
        teacherDAO.viewTeachers();
            System.out.println("Connection successful!");
        } else {
            System.out.println("Connection failed!");
        }
    }
}
