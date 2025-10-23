package api.tchiiwa.microservice.features.comment.infrastructure.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import api.tchiiwa.microservice.features.comment.application.ports.out.CommentRepositoryOutPort;
import api.tchiiwa.microservice.features.comment.domain.exceptions.CommentNotFoundException;
import api.tchiiwa.microservice.features.comment.domain.mappers.CommentMapper;
import api.tchiiwa.microservice.features.comment.domain.models.CommentModel;
import api.tchiiwa.microservice.features.comment.infrastructure.entity.CommentEntity;
import io.quarkus.panache.common.Page;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class CommentRepository implements CommentRepositoryOutPort {
    private PnCommentRepository commentRepository;
    private CommentMapper commentMapper;

    @Inject
    public CommentRepository(PnCommentRepository commentRepository, CommentMapper commentMapper) {
        this.commentRepository = commentRepository;
        this.commentMapper = commentMapper;
    }

    @Override
    public void create(CommentModel model) {
        CommentEntity commentEntity = commentMapper.fromModelToEntity(model);
        this.commentRepository.persist(commentEntity);
    }

    @Override
    public boolean deleteById(Long id) {
        return this.commentRepository.deleteById(id);
    }

    @Override
    public List<CommentModel> findAll() {
        return this.commentRepository
                .findAll()
                .stream()
                .map(commentMapper::fromEntityToModel)
                .toList();
    }

    @Override
    public List<CommentModel> findAll(int page, int size) {
        return this.commentRepository
                .findTopLevelComments()
                .page(page, size)
                .stream()
                .map(commentMapper::fromEntityToModel)
                .toList();
    }

    @Override
    public List<CommentModel> findReplies(Long parentId, int repliesPage, int repliesSize) {
        return this.commentRepository
                .findReplies(parentId)
                .page(Page.of(repliesPage, repliesSize))
                .list()
                .stream()
                .map(commentMapper::fromEntityToModel)
                .toList();
    }

    @Override
    public Optional<CommentModel> findById(Long id) {
        return this.commentRepository
                .findByIdOptional(id)
                .map(commentMapper::fromEntityToModel);
    }

    @Override
    public Optional<CommentModel> findByUuid(UUID uuid) {

        return this.commentRepository
                .find("uuid", uuid)
                .firstResultOptional()
                .map(commentMapper::fromEntityToModel);
    }

    @Override
    public void update(CommentModel model) {

        CommentEntity commentEntity = commentRepository
                .findByIdOptional(model.getId())
                .orElseThrow(() -> new CommentNotFoundException("user Id not found"));

        if (model.getContent() != null) {
            commentEntity.setContent(model.getContent());
        }

        if (model.getTargetId() != null) {
            commentEntity.setTargetId(model.getTargetId());
        }

        if (model.getTargetTypeEnum() != null) {
            commentEntity.setTargetTypeEnum(model.getTargetTypeEnum());
        }

        if (model.getTotalReplies() != null) {
            commentEntity.setTotalReplies(model.getTotalReplies());
        }

    }

    @Override
    public void updateTotalReplies(CommentModel model) {
        this.commentRepository.update("totalReplies = ?1 where id= ?2", model.getTotalReplies(), model.getId());

    }

}
