
package model;

import java.util.Date;

public class Project {
     private int projectID;
    private String title;
    private String description;
    private String filePath;
    private Date uploadDate;
     
    public Project(int projectID, String title, String description, String filePath, Date uploadDate) {
        this.projectID = projectID;
        this.title = title;
        this.description = description;
        this.filePath = filePath;
        this.uploadDate = uploadDate;
    }

    // getters
    public int getProjectID() { return projectID; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getFilePath() { return filePath; }
    public Date getUploadDate() { return uploadDate; }
}
