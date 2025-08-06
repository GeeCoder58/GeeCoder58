package model;

public class Batch {
    private int batchId;
    private String batchName;
    private String schedule;
    private int courseId;

    public Batch() {}

    public Batch(int batchId, String batchName, String schedule, int courseId) {
        this.batchId = batchId;
        this.batchName = batchName;
        this.schedule = schedule;
        this.courseId = courseId;
    }

    // Getters and Setters
    public int getBatchId() { return batchId; }
    public void setBatchId(int batchId) { this.batchId = batchId; }

    public String getBatchName() { return batchName; }
    public void setBatchName(String batchName) { this.batchName = batchName; }

    public String getSchedule() { return schedule; }
    public void setSchedule(String schedule) { this.schedule = schedule; }

    public int getCourseId() { return courseId; }
    public void setCourseId(int courseId) { this.courseId = courseId; }
}
