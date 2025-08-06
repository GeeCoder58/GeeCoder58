package dao;

import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Student;

public class StudentDAO {

    private Connection conn;

    public StudentDAO() throws SQLException {
        conn = DBConnection.getConnection();
    }

    // Insert new student (ensure user already exists in users table)
    public boolean addStudent(Student student) {
        String sql = "INSERT INTO student (std_id, course_id, attend_id, announce_id, user_id) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, student.getStdId());
            stmt.setInt(2, student.getCourseId());
            stmt.setInt(3, student.getAttendId());
            stmt.setInt(4, student.getAnnounceId());
            stmt.setInt(5, student.getUserId());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get student by student ID
    public Student getStudentById(int stdId) {
        String sql = "SELECT * FROM student WHERE std_id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, stdId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Student(
                    rs.getInt("std_id"),
                    rs.getInt("course_id"),
                    rs.getInt("attend_id"),
                    rs.getInt("announce_id"),
                    rs.getInt("user_id")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Get all students
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM student";
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Student student = new Student(
                    rs.getInt("std_id"),
                    rs.getInt("course_id"),
                    rs.getInt("attend_id"),
                    rs.getInt("announce_id"),
                    rs.getInt("user_id")
                );
                students.add(student);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }

    // Update student record
    public boolean updateStudent(Student student) {
        String sql = "UPDATE student SET course_id = ?, attend_id = ?, announce_id = ?, user_id = ? WHERE std_id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, student.getCourseId());
            stmt.setInt(2, student.getAttendId());
            stmt.setInt(3, student.getAnnounceId());
            stmt.setInt(4, student.getUserId());
            stmt.setInt(5, student.getStdId());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Delete student record
    public boolean deleteStudent(int stdId) {
        String sql = "DELETE FROM student WHERE std_id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, stdId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void updatupdateStudenteStudent(Student student) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
