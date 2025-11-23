package ua.repository;

import org.junit.jupiter.api.Test;
import ua.model.*;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MessageRepositoryTest {

    @Test
    void testSortBySender() {
        MessageRepository repo = new MessageRepository();

        User a = User.create("alex", "a@mail.com");
        User b = User.create("ivan", "i@mail.com");

        repo.add(Message.create(b, a, "1"));
        repo.add(Message.create(a, b, "2"));

        List<Message> sorted = repo.sortBySender();

        assertEquals("alex", sorted.get(0).sender().username());
    }

    @Test
    void testSortByReceiver() {
        MessageRepository repo = new MessageRepository();

        User a = User.create("alex", "a@mail.com");
        User b = User.create("ivan", "i@mail.com");

        repo.add(Message.create(a, b, "1"));
        repo.add(Message.create(b, a, "2"));

        List<Message> sorted = repo.sortByReceiver();

        assertEquals("alex", sorted.get(0).receiver().username());
    }

    @Test
    void testSortByContentLength() {
        MessageRepository repo = new MessageRepository();

        User a = User.create("alex", "a@mail.com");

        repo.add(Message.create(a, a, "hi"));
        repo.add(Message.create(a, a, "hello world"));

        List<Message> sorted = repo.sortByContentLength();

        assertEquals("hi", sorted.get(0).content());
    }
}
