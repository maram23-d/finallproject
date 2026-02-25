
package model;


import java.util.Date;

public class Comment {
   
    private int commentID;
    private String text;
    private Date date;

    public Comment(int commentID, String text, Date date) {
        this.commentID = commentID;
        this.text = text;
        this.date = date;
    }

    
    public int getCommentID() {
        return commentID;
    }

    public String getText() {
        return text;
    }

    public Date getDate() {
        return date;
    }
}
