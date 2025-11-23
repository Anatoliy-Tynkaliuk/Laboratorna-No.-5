package ua.repository;

import ua.model.User;
import java.util.Comparator;
import java.util.List;
import java.util.logging.Logger;

public class UserRepository extends GenericRepository<User> {

    private static final Logger logger = Logger.getLogger(UserRepository.class.getName());

    public UserRepository() {
        super(User::username);
    }

    public List<User> sortByUsername() {
        logger.info("Сортування юзерів за username");
        return getAll().stream()
                .sorted(User.byUsername())
                .toList();
    }

    public List<User> sortByEmail() {
        logger.info("Сортування юзерів за email");
        return getAll().stream()
                .sorted(User.byEmail())
                .toList();
    }

    public List<User> sortByRegistrationDate() {
        logger.info("Сортування юзерів за registrationDate");
        return getAll().stream()
                .sorted(User.byRegistrationDate())
                .toList();
    }
}
