package Model;

import java.io.InputStream;
import java.sql.Timestamp;

public class DataVideo 
{
    // 🔹 Fields based on CODECAMPUS_VIDEOS table
    private String title;
    private String description;

    private InputStream video;

    private Timestamp uploadDate;
    private Timestamp timeForJoin;

    // 🔹 Title
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    // 🔹 Description
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    // 🔹 Video (BLOB)
    public InputStream getVideo() {
        return video;
    }
    public void setVideo(InputStream video) {
        this.video = video;
    }

    // 🔹 Upload Date
    public Timestamp getUploadDate() {
        return uploadDate;
    }
    public void setUploadDate(Timestamp uploadDate) {
        this.uploadDate = uploadDate;
    }

    // 🔹 Time For Join
    public Timestamp getTimeForJoin() {
        return timeForJoin;
    }
    public void setTimeForJoin(Timestamp timeForJoin) {
        this.timeForJoin = timeForJoin;
    }

}//close of class