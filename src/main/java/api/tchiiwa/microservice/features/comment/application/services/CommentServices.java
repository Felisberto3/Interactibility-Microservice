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
                        () -> new CourseNotFoundException("course not found with id " +
                                commentModel.getTargetId()));

        Long totalComments = courseModel.getTotalComments() != null ? courseModel.getTotalComments() + 1 : 1;

        courseModel.setTotalComments(totalComments);

        // create comment and update courseEntity
        this.commentRepository.create(commentModel);

        this.courseRepository.update(courseModel);

    }

    @Transactional
    @Override
    public void delete(Long id) {
        CommentModel commentModel = this.commentRepository.findById(id)
                .orElseThrow(() -> new CommentNotFoundException("Comment Id not Found with id " + id));

        CourseModel courseModel = this.courseRepository
                .findByUuid(commentModel.getTargetId())
                .orElseThrow(() -> new CommentNotFoundException(
                        "course Id not Found with id " + commentModel.getTargetId()));

        Long totalComments = courseModel.getTotalComments();

        if (totalComments == null || totalComments.compareTo(2L) < 0) {
            totalComments = 0L;
        } else {
            totalComments--;
        }

        courseModel.setTotalComments(totalComments);

        // delete and udpate course
        this.commentRepository.deleteById(id);

        this.courseRepository.update(courseModel);
    }

    @Transactional
    @Override
    public PaginatedCommentResponseDto getAll(PaginationCommentRequestDto dto) {
        PaginatedCommentResponseDto response = new PaginatedCommentResponseDto();

        long allComments = this.commentRepository.findAll().size();

        // Lista completa só para cálculo
        List<CommentModel> filteredList = this.commentRepository.findAll(0, Integer.MAX_VALUE);

        // Buscar comentários principais paginados
        List<CommentModel> pagedComments = this.commentRepository.findAll(dto.getPage(), dto.getSize());

        // Transformar em DTO + incluir replies paginadas
        List<CommentResponseDto> comments = pagedComments.stream()
                .map(comment -> {
                    CommentResponseDto dtoResponse = commentMapper.fromModelToResponseDto(comment);

                    // Buscar replies paginadas para este comentário
                    List<CommentModel> replies = commentRepository.findReplies(
                            comment.getId(),
                            dto.getRepliesPage(),
                            dto.getRepliesSize());

                    dtoResponse.setReplies(
                            replies.stream()
                                    .map(commentMapper::fromModelToResponseDto)
                                    .toList());

                    return dtoResponse;
                })
                .toList();

        // Calcular detalhes de paginação dos comentários principais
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

        // Set final response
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
