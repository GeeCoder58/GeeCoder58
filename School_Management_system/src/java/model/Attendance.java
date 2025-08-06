package model;

import java.util.Date;

public class Attendance {
    private int attendanceId;
    private int studentId;
    private Date date;
    private boolean present;

    public Attendance() {}

    public Attendance(int attendanceId, int studentId, Date date, boolean present) {
        this.attendanceId = attendanceId;
        this.studentId = studentId;
        this.date = date;
        this.present = present;
    }

    // Getters and Setters
    public int getAttendanceId() { return attendanceId; }
    public void setAttendanceId(int attendanceId) { this.attendanceId = attendanceId; }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public boolean isPresent() { return present; }
    public void setPresent(boolean present) { this.present = present; }
}
