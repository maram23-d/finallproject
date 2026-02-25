
package view;

import model.Comment;
public class CommentView {
     public void displayCommentInfo(Comment comment) {
        System.out.println("Comment ID: " + comment.getCommentID());
        System.out.println("Text: " + comment.getText());
        System.out.println("Date: " + comment.getDate());
    }

    public void showNotification(String msg) {
        System.out.println("Notification: " + msg);
    }
}
