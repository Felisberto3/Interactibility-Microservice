package api.tchiiwa.microservice.features.comment.application.services;

import java.util.List;
import java.util.UUID;

import api.tchiiwa.microservice.features.comment.application.dtos.CommentCreateRequestDto;
import api.tchiiwa.microservice.features.comment.application.dtos.CommentResponseDto;
import api.tchiiwa.microservice.features.comment.application.dtos.CommentUpdateRequestDto;
import api.tchiiwa.microservice.features.comment.application.dtos.PaginatedCommentResponseDto;
import api.tchiiwa.microservice.features.comment.application.dtos.PaginationCommentRequestDto;
import api.tchiiwa.microservice.features.comment.application.ports.in.CommentServiceInPort;
import api.tchiiwa.microservice.features.comment.domain.exceptions.CommentNotFoundException;
import api.tchiiwa.microservice.features.comment.domain.exceptions.CommentNotValidException;
import api.tchiiwa.microservice.features.comment.domain.mappers.CommentMapper;
import api.tchiiwa.microservice.features.comment.domain.models.CommentModel;
import api.tchiiwa.microservice.features.comment.infrastructure.repository.CommentRepository;
import api.tchiiwa.microservice.imports.course.domain.exceptions.CourseNotFoundException;
import api.tchiiwa.microservice.imports.course.domain.models.CourseModel;
import api.tchiiwa.microservice.imports.course.infrastructure.repository.CourseRepository;
import api.tchiiwa.microservice.imports.user.domain.exceptions.UserNotFoundException;
import api.tchiiwa.microservice.imports.user.domain.models.UserModel;
import api.tchiiwa.microservice.imports.user.infrastructure.repository.UserRepository;
import api.tchiiwa.microservice.root.shared.dtos.PaginationResponseDTO;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class CommentServices implements CommentServiceInPort {
    private CommentMapper commentMapper;
    private UserRepository userRepository;
    private CommentRepository commentRepository;
    private CourseRepository courseRepository;

    @Inject
    public CommentServices(
            CommentMapper commentMapper, UserRepository userRepository,
            CommentRepository commentRepository, CourseRepository courseRepository) {
        this.commentMapper = commentMapper;
        this.userRepository = userRepository;
        this.commentRepository = commentRepository;
        this.courseRepository = courseRepository;
    }

    @Transactional
    @Override
    public void create(CommentCreateRequestDto dto) {

        UserModel userModel = userRepository
                .findByUuid(dto.getUserId())
                .orElseThrow(() -> new UserNotFoundException("User not found with id " + dto.getUserId()));

        CommentModel commentModel = new CommentModel();

        commentModel.setContent(dto.getContent());
        commentModel.setTargetId(dto.getTargetId());
        commentModel.setTargetTypeEnum(dto.getTargetType());
        commentModel.setUser(userModel);

        if (dto.getParentCommentId() != null) {
            CommentModel commentParentModel = this.commentRepository
                    .findByUuid(dto.getParentCommentId())
                    .orElseThrow(() -> new CommentNotFoundException(
                            "Comment Id ' " + dto.getParentCommentId() + " ' not found in database "));

            Long oldTotalParentReplies = commentParentModel.getTotalReplies();
            Long totalParantReplies = oldTotalParentReplies != null ? oldTotalParentReplies + 1 : 1;

            commentParentModel.setTotalReplies(totalParantReplies);

            this.commentRepository.updateTotalReplies(commentParentModel);

            commentModel.setParentComment(commentParentModel);
        }

        CourseModel courseModel = this.courseRepository.findByUuid(commentModel.getTargetId())
                .orElseThrow(
                        () -> new CourseNotFoundException("course not found with id " + commentModel.getTargetId()));

        Long totalComments = courseModel.getTotalComments() != null ? courseModel.getTotalComments() + 1 : 1;

        courseModel.setTotalComments(totalComments);

        // create comment and update courseEntity
        this.commentRepository.create(commentModel);

        this.courseRepository.update(courseModel);

    }

    @Transactional
    @Override
    public void delete(Long id) {
        this.commentRepository
                .findById(id)
                .orElseThrow(() -> new CommentNotFoundException("Comment Id not Found with id " + id));

        this.commentRepository.deleteById(id);

    }

    @Transactional
    @Override
    public PaginatedCommentResponseDto getAll(PaginationCommentRequestDto dto) {
        PaginatedCommentResponseDto response = new PaginatedCommentResponseDto();

        long allComments = this.commentRepository.findAll().size();

        List<CommentModel> filteredList = this.commentRepository.findAll(
                0,
                Integer.MAX_VALUE);

        // Fetch paginated comments
        List<CommentResponseDto> comments = this.commentRepository
                .findAll(dto.getPage(), dto.getSize())
                .stream()
                .map(commentMapper::fromModelToResponseDto)
                .toList();

        // Calculate pagination details
        int totalItems = filteredList.size();
        int totalPages = (int) Math.ceil((double) totalItems / dto.getSize());
        Integer nextPage = (dto.getPage() + 1 >= totalPages) ? null : dto.getPage() + 1;

        // Build pagination response
        PaginationResponseDTO pagination = new PaginationResponseDTO();
        pagination.setCurrentPage(dto.getPage());
        pagination.setTotalItems(totalItems);
        pagination.setTotalCurrentItems(comments.size());
        pagination.setTotalPages(totalPages);
        pagination.setNextPage(nextPage);
        pagination.setAllItems(allComments);

        // Set response data
        response.setComments(comments);
        response.setPaginationResponseDTO(pagination);

        return response;
    }

    @Transactional
    @Override
    public CommentResponseDto getById(String id) {
        try {
            UUID uuid = UUID.fromString(id);

            return this.commentRepository
                    .findByUuid(uuid)
                    .map(commentMapper::fromModelToResponseDto)
                    .orElseThrow(() -> new CommentNotFoundException("Comment Not found with uuid " + uuid));
        } catch (Exception e) {
            try {
                Long longId = Long.parseLong(id);

                return this.commentRepository
                        .findById(longId)
                        .map(commentMapper::fromModelToResponseDto)
                        .orElseThrow(() -> new CommentNotFoundException("Comment Not found with id " + longId));
            } catch (Exception ex) {
                throw new CommentNotValidException("Comment Id not Valid");
            }
        }
    }

    @Transactional
    @Override
    public void update(Long id, CommentUpdateRequestDto dto) {
        this.commentRepository
                .findById(id)
                .orElseThrow(() -> new CommentNotFoundException("Comment not Found"));

        CommentModel commentModel = new CommentModel();

        commentModel.setContent(dto.getContent());

        commentModel.setId(id);

        this.commentRepository.update(commentModel);
    }

}
