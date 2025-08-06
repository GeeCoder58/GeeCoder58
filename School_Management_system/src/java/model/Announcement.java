package model;

import java.util.Date;

public class Announcement {
    private int announcementId;
    private String title;
    private String content;
    private Date datePosted;

    public Announcement() {}

    public Announcement(int announcementId, String title, String content, Date datePosted) {
        this.announcementId = announcementId;
        this.title = title;
        this.content = content;
        this.datePosted = datePosted;
    }

    // Getters and Setters
    public int getAnnouncementId() { return announcementId; }
    public void setAnnouncementId(int announcementId) { this.announcementId = announcementId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public Date getDatePosted() { return datePosted; }
    public void setDatePosted(Date datePosted) { this.datePosted = datePosted; }
}
