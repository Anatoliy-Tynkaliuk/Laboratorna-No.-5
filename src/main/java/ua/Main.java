package ua;

import ua.model.*;
import ua.repository.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {

        System.out.println("========== СОЦІАЛЬНА МЕРЕЖА ==========\n");


        UserRepository userRepo = new UserRepository();
        PostRepository postRepo = new PostRepository();
        CommentRepository commentRepo = new CommentRepository();
        MessageRepository messageRepo = new MessageRepository();
        FriendRequestRepository requestRepo = new FriendRequestRepository();



        User u1 = new User("alex", "alex@mail.com", LocalDate.of(2024, 1, 1));
        User u2 = new User("ivan", "ivan@mail.com", LocalDate.of(2023, 5, 12));
        User u3 = new User("pavlo", "pavlo@mail.com", LocalDate.of(2023, 2, 20));

        Post p1 = new Post(u1, "Hello world!", PostType.TEXT,
                LocalDateTime.of(2024, 1, 1, 10, 0));
        Post p2 = new Post(u2, "My picture", PostType.IMAGE,
                LocalDateTime.of(2024, 1, 3, 15, 30));
        Post p3 = new Post(u1, "Video post example", PostType.VIDEO,
                LocalDateTime.of(2024, 1, 2, 12, 0));

        Comment c1 = new Comment(u2, "Nice post!",
                LocalDateTime.of(2023, 1, 3, 17, 40));
        Comment c2 = new Comment(u1, "Thanks!",
                LocalDateTime.of(2023, 1, 3, 19, 10));

        Message m1 = new Message(u1, u2, "Hi Bob!",
                LocalDateTime.of(2024, 1, 1, 9, 0));
        Message m2 = new Message(u2, u1, "Hello Alex!",
                LocalDateTime.of(2024, 1, 1, 9, 5));
        Message m3 = new Message(u3, u1, "Hey guys!",
                LocalDateTime.of(2024, 1, 2, 14, 0));

        FriendRequest r1 = new FriendRequest(u1, u2,
                FriendRequest.Status.PENDING,
                LocalDateTime.of(2024, 1, 1, 8, 0));

        FriendRequest r2 = new FriendRequest(u3, u1,
                FriendRequest.Status.ACCEPTED,
                LocalDateTime.of(2024, 1, 3, 10, 15));



        userRepo.add(u1);
        userRepo.add(u2);
        userRepo.add(u3);

        postRepo.add(p1);
        postRepo.add(p2);
        postRepo.add(p3);

        commentRepo.add(c1);
        commentRepo.add(c2);

        messageRepo.add(m1);
        messageRepo.add(m2);
        messageRepo.add(m3);

        requestRepo.add(r1);
        requestRepo.add(r2);


        System.out.println("\n===== USERS: sortByIdentity (ASC) =====");
        userRepo.sortByIdentity("asc").forEach(System.out::println);

        System.out.println("\n===== USERS: sortByIdentity (DESC) =====");
        userRepo.sortByIdentity("desc").forEach(System.out::println);


        System.out.println("\n===== USERS: sortByEmail =====");
        userRepo.sortByEmail().forEach(System.out::println);

        System.out.println("\n===== USERS: sortByRegistrationDate =====");
        userRepo.sortByRegistrationDate().forEach(System.out::println);


        System.out.println("\n===== POSTS: sortByDate =====");
        postRepo.sortByDate().forEach(System.out::println);

        System.out.println("\n===== POSTS: sortByContentLength =====");
        postRepo.sortByContentLength().forEach(System.out::println);

        System.out.println("\n===== POSTS: sortByType =====");
        postRepo.sortByType().forEach(System.out::println);


        System.out.println("\n===== COMMENTS: sortByDate =====");
        commentRepo.sortByDate().forEach(System.out::println);

        System.out.println("\n===== COMMENTS: sortByLength =====");
        commentRepo.sortByLength().forEach(System.out::println);

        System.out.println("\n===== COMMENTS: sortByUser =====");
        commentRepo.sortByUser().forEach(System.out::println);


        System.out.println("\n===== MESSAGES: sortBySender =====");
        messageRepo.sortBySender().forEach(System.out::println);

        System.out.println("\n===== MESSAGES: sortByReceiver =====");
        messageRepo.sortByReceiver().forEach(System.out::println);

        System.out.println("\n===== MESSAGES: sortByContentLength =====");
        messageRepo.sortByContentLength().forEach(System.out::println);


        System.out.println("\n===== FRIEND REQUESTS: sortByDate =====");
        requestRepo.sortByDate().forEach(System.out::println);

        System.out.println("\n===== FRIEND REQUESTS: sortByStatus =====");
        requestRepo.sortByStatus().forEach(System.out::println);

        System.out.println("\n===== FRIEND REQUESTS: sortBySender =====");
        requestRepo.sortBySender().forEach(System.out::println);

        System.out.println("\n\n========== Кінець демонстрації ==========");
    }
}
