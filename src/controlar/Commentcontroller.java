
package controlar;

import model.Comment;
import view.CommentView;
public class Commentcontroller {
    private Comment comment;
    private CommentView view;

    // Constructor
    public Commentcontroller(Comment c, CommentView v) {
        this.comment = c;
        this.view = v;
    }

    // إضافة تعليق
    public void addComment() {
        view.showNotification("Comment Added Successfully");
    }

    // عرض التعليق
    public void viewComment() {
        view.displayCommentInfo(comment);
    }
}
