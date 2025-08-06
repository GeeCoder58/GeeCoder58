package model;

public class Student extends User {
    private int stdId;
    private int courseId;
    private int attendId;
    private int announceId;

    public Student() {
        super();
    }

    public Student(int stdId, int courseId, int attendId, int announceId, int userId, String firstName,
                   String lastName, String email, String password, String gender, String idNumber,
                   String phone1, String phone2, int addressId, String userRole, String status) {
        super(userId, firstName, lastName, email, password, gender, idNumber, phone1, phone2, addressId, userRole, status);
        this.stdId = stdId;
        this.courseId = courseId;
        this.attendId = attendId;
        this.announceId = announceId;
    }

    // Getters and Setters

    public int getStdId() {
        return stdId;
    }

    public void setStdId(int stdId) {
        this.stdId = stdId;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public int getAttendId() {
        return attendId;
    }

    public void setAttendId(int attendId) {
        this.attendId = attendId;
    }

    public int getAnnounceId() {
        return announceId;
    }

    public void setAnnounceId(int announceId) {
        this.announceId = announceId;
    }
}
