package api.tchiiwa.microservice.features.comment.infrastructure.repository;

import api.tchiiwa.microservice.features.comment.infrastructure.entity.CommentEntity;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PnCommentRepository implements PanacheRepository<CommentEntity> {
    public PanacheQuery<CommentEntity> findTopLevelComments() {
        return find("parentComment is null");
    }

    public PanacheQuery<CommentEntity> findReplies(Long parentId) {
        return find("parentComment.id", parentId);
    }
}
