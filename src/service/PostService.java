package service;

import domain.Comment;
import domain.Post;

import java.util.ArrayList;
import java.util.List;

public class PostService {

    private final List<Post> posts = new ArrayList<>();
    private int id = 1;

    public int create(String title) {
        Post post = new Post(id++, title);
        posts.add(post);
        return post.getId();
    }

    public Post get(int id) {
        for (Post post : posts) {
            if (post.getId() == id) {
                return post;
            }
        }
        return null;
    }

    public List<Post> getPosts() {
        return posts;
    }

    public void update(int id, String title) {
        for (Post post : posts) {
            if (post.getId() == id) {
                post.update(title);
                break;
            }
        }
    }

    public void delete(int id) {
        for (Post post : posts) {
            if (post.getId() == id) {
                posts.remove(post);
                break;
            }
        }
    }
}
