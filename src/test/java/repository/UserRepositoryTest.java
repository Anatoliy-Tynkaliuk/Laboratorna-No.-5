package ua.repository;

import org.junit.jupiter.api.Test;
import ua.model.User;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class UserRepositoryTest {

    @Test
    void testAddAndFindByIdentity() {
        UserRepository repo = new UserRepository();
        User u = User.create("alex", "alex@mail.com");

        repo.add(u);

        assertNotNull(repo.findByIdentity("alex"));
    }

    @Test
    void testFindByIdentityNotFound() {
        UserRepository repo = new UserRepository();
        assertNull(repo.findByIdentity("unknown"));
    }

    @Test
    void testSortByIdentityAsc() {
        UserRepository repo = new UserRepository();

        repo.add(User.create("pavlo", "p@mail.com"));
        repo.add(User.create("ivan", "i@mail.com"));
        repo.add(User.create("alex", "a@mail.com"));

        List<User> sorted = repo.sortByIdentity("asc");

        assertEquals("alex", sorted.get(0).username());
        assertEquals("ivan", sorted.get(1).username());
        assertEquals("pavlo", sorted.get(2).username());
    }

    @Test
    void testSortByIdentityDesc() {
        UserRepository repo = new UserRepository();

        repo.add(User.create("alex", "a@mail.com"));
        repo.add(User.create("ivan", "i@mail.com"));

        List<User> sorted = repo.sortByIdentity("desc");

        assertEquals("ivan", sorted.get(0).username());
        assertEquals("alex", sorted.get(1).username());
    }

    @Test
    void testSortByEmail() {
        UserRepository repo = new UserRepository();

        repo.add(User.create("alex", "z@mail.com"));
        repo.add(User.create("ivan", "a@mail.com"));

        List<User> sorted = repo.sortByEmail();

        assertEquals("a@mail.com", sorted.get(0).email());
        assertEquals("z@mail.com", sorted.get(1).email());
    }

    @Test
    void testSortByRegistrationDate() {
        UserRepository repo = new UserRepository();

        User u1 = new User("alex", "a@mail.com", LocalDate.of(2025, 1, 1));
        User u2 = new User("ivan", "i@mail.com", LocalDate.of(2024, 1, 1));

        repo.add(u1);
        repo.add(u2);

        List<User> sorted = repo.sortByRegistrationDate();

        assertEquals("ivan", sorted.get(0).username());
    }
}
