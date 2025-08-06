package dao;

import model.Attendance;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AttendanceDAO {

    public void addAttendance(Attendance attendance) {
        String sql = "INSERT INTO attendance (fullName, dateTime, course_id, student_id) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, attendance.getFullName());
            ps.setString(2, attendance.getDateTime());
            ps.setInt(3, attendance.getCourseId());
            ps.setInt(4, attendance.getStudentId());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Attendance> getAllAttendance() {
        List<Attendance> list = new ArrayList<>();
        String sql = "SELECT * FROM attendance";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Attendance att = new Attendance(
                        rs.getInt("attend_id"),
                        rs.getString("fullName"),
                        rs.getString("dateTime"),
                        rs.getInt("course_id"),
                        rs.getInt("student_id")
                );
                list.add(att);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}
