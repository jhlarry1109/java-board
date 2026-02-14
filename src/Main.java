import controller.PostController;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        PostController postController = new PostController();

        while (true) {
            System.out.println("===========");
            System.out.println("게시글 작성: 1");
            System.out.println("게시글 목록: 2");
            System.out.println("게시글 조회: 3");
            System.out.println("게시글 수정: 4");
            System.out.println("게시글 삭제: 5");
            System.out.println("종료: 6");
            System.out.println("===========");

            int n = Integer.parseInt(input.nextLine());

            if (n == 1) {
                postController.create();
            } else if (n == 2) {
                postController.getList();
            } else if (n == 3) {
                postController.get();
            } else if (n == 4) {
                postController.update();
            } else if (n == 5) {
                postController.delete();
            } else if (n == 6) {
                break;
            } else {
                System.out.println("잘못된 입력입니다.");
            }
        }
    }
}