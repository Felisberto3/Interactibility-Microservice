package api.tchiiwa.microservice.features.comment.application.ports.out;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import api.tchiiwa.microservice.features.comment.domain.models.CommentModel;

public interface CommentRepositoryOutPort {
    Optional<CommentModel> findById(Long id);

    Optional<CommentModel> findByUuid(UUID uuid);

    void update(CommentModel model);

    boolean deleteById(Long id);

    List<CommentModel> findAll();

    List<CommentModel> findAll(int page, int size);

    void create(CommentModel model);

    void updateTotalReplies(CommentModel model);

    List<CommentModel> findReplies(Long parentId, int repliesPage, int repliesSize);

}
