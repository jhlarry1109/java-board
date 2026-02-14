package controller;


import domain.Post;
import service.CommentService;
import service.PostService;

import java.util.List;
import java.util.Scanner;

public class PostController {

    private final PostService postService = new PostService();
    private final CommentService commentService = new CommentService();
    private final Scanner input = new Scanner(System.in);

    public void create() {
        System.out.print("제목 입력: ");
        String title = input.nextLine();
        int response = postService.create(title);
        System.out.println("postId: " + response);
    }

    public void get() {
        System.out.print("id 입력: ");
        int id = Integer.parseInt(input.nextLine());
        Post post = postService.get(id);
        if (post == null) {
            System.out.println("Post를 찾을 수 없습니다.");
            return;
        }
        System.out.println("title: " + post.getTitle());
        System.out.println("postId: " + post.getId());
        System.out.println("----------");
        List<String> comments = commentService.getComments(id);
        for (String comment : comments) {
            System.out.println(comment);
        }
        System.out.println("----------");
        System.out.println("댓글 작성: 1");
        System.out.println("나가기: 2");
        int n = Integer.parseInt(input.nextLine());

        if (n == 1) {
            System.out.print("댓글 입력: ");
            String content = input.nextLine();
            commentService.create(id, content);
            System.out.println("postId: " + id);
        }
    }

    public void getList() {
        List<Post> posts = postService.getPosts();
        System.out.println(("게시글 목록"));
        for (Post post : posts) {
            System.out.println(post.getTitle() + "|" + post.getId());
        }
    }

    public void update() {
        System.out.print("id 입력: ");
        int id = Integer.parseInt(input.nextLine());
        System.out.print("제목 입력: ");
        String title = input.nextLine();
        postService.update(id,title);
    }

    public void delete() {
        System.out.print("id 입력: ");
        int id = Integer.parseInt(input.nextLine());
        postService.delete(id);
    }
}
