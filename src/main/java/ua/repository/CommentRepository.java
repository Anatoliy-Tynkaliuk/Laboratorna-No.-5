package ua.repository;

import ua.model.Comment;
import java.util.List;
import java.util.logging.Logger;

public class CommentRepository extends GenericRepository<Comment> {

    private static final Logger logger = Logger.getLogger(CommentRepository.class.getName());

    public CommentRepository() {
        super(c -> c.user().username() + "#" + c.commentDate());
    }

    public List<Comment> sortByDate() {
        logger.info("Сортування коментарів за датою");
        return getAll().stream().sorted(Comment.byDate()).toList();
    }

    public List<Comment> sortByLength() {
        logger.info("Сортування коментарів за довжиною");
        return getAll().stream().sorted(Comment.byContentLength()).toList();
    }

    public List<Comment> sortByUser() {
        logger.info("Сортування коментарів за юзером");
        return getAll().stream().sorted(Comment.byUser()).toList();
    }
}
