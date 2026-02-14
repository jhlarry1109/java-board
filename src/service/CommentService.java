package service;

import domain.Comment;

import java.util.ArrayList;
import java.util.List;

public class CommentService {

    private final List<Comment> comments = new ArrayList<>();

    public int create(int postId, String content) {
        Comment comment = new Comment(postId, content);
        comments.add(comment);
        return postId;
    }

    public List<String> getComments(int postId) {
        List<String> postComments = new ArrayList<>();
        for (Comment comment : comments) {
            if (comment.getPostId() == postId) {
                postComments.add(comment.getContent());
            }
        }
        return postComments;
    }
}
