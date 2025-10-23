package api.tchiiwa.microservice.features.share.application.services;

import java.util.List;
import java.util.UUID;

import api.tchiiwa.microservice.features.comment.domain.exceptions.CommentNotFoundException;
import api.tchiiwa.microservice.features.share.application.dtos.ShareCreateRequestDto;
import api.tchiiwa.microservice.features.share.application.dtos.SharePaginatedResposeDto;
import api.tchiiwa.microservice.features.share.application.dtos.SharePaginationRequestDto;
import api.tchiiwa.microservice.features.share.application.dtos.ShareResponseDto;
import api.tchiiwa.microservice.features.share.application.ports.in.ShareServiceInPort;
import api.tchiiwa.microservice.features.share.domain.exceptions.ShareIdNotValidException;
import api.tchiiwa.microservice.features.share.domain.exceptions.ShareNotFoundException;
import api.tchiiwa.microservice.features.share.domain.mappers.ShareMapper;
import api.tchiiwa.microservice.features.share.domain.models.ShareModel;
import api.tchiiwa.microservice.features.share.infrastructure.repository.ShareRepository;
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
public class ShareService implements ShareServiceInPort {
    private ShareRepository shareRepository;
    private UserRepository userRepository;
    private ShareMapper shareMapper;
    private CourseRepository courseRepository;

    @Inject
    public ShareService(ShareRepository shareRepository, ShareMapper shareMapper, UserRepository userRepository,
            CourseRepository courseRepository) {
        this.shareRepository = shareRepository;
        this.userRepository = userRepository;
        this.shareMapper = shareMapper;
        this.courseRepository = courseRepository;
    }

    @Transactional
    @Override
    public void create(ShareCreateRequestDto dto) {

        ShareModel shareModel = new ShareModel();
        shareModel.setSharedTo(dto.getSharedTo());
        shareModel.setTargetType(dto.getTargetType());
        shareModel.setTargetId(dto.getTargetId());

        UserModel userModel = userRepository.findByUuid(dto.getUserId())
                .orElseThrow(() -> new UserNotFoundException("User Id not found"));

        shareModel.setUser(userModel);

        CourseModel courseModel = this.courseRepository
                .findByUuid(shareModel.getTargetId())
                .orElseThrow(
                        () -> new CourseNotFoundException("course not found with id " + shareModel.getTargetId()));

        Long totalComments = courseModel.getTotalShares() != null ? courseModel.getTotalShares() + 1 : 1;

        courseModel.setTotalShares(totalComments);

        // create share and update courseEntity
        this.courseRepository.update(courseModel);

        this.shareRepository.create(shareModel);
    }

    @Transactional
    @Override
    public void delete(Long id) {
        ShareModel shareModel = this.shareRepository
                .findById(id)
                .orElseThrow(() -> new ShareNotFoundException("Share not foud with id " + id));

        CourseModel courseModel = this.courseRepository
                .findByUuid(shareModel.getTargetId())
                .orElseThrow(() -> new ShareNotFoundException("course Id not Found with id " +
                        shareModel.getTargetId()));

        Long totalShares = courseModel.getTotalShares();

        if (totalShares == null || totalShares.compareTo(2L) < 0) {
            totalShares = 0L;
        } else {
            totalShares--;
        }

        courseModel.setTotalShares(totalShares);

        // delete and udpate course

        this.courseRepository.update(courseModel);

        this.shareRepository.deleteShareById(id);

    }

    @Transactional
    @Override
    public SharePaginatedResposeDto getAll(SharePaginationRequestDto dto) {

        SharePaginatedResposeDto response = new SharePaginatedResposeDto();

        long allShares = this.shareRepository.findAll().size();

        List<ShareModel> filteredList = this.shareRepository.findAll(
                0,
                Integer.MAX_VALUE);

        List<ShareResponseDto> shares = this.shareRepository
                .findAll(dto.getPage(), dto.getSize())
                .stream()
                .map(this.shareMapper::fromModelToResponseDto)
                .toList();

        // Calculate pagination details
        int totalItems = filteredList.size();
        int totalPages = (int) Math.ceil((double) totalItems / dto.getSize());
        Integer nextPage = (dto.getPage() + 1 >= totalPages) ? null : dto.getPage() + 1;

        // Build pagination response
        PaginationResponseDTO pagination = new PaginationResponseDTO();
        pagination.setCurrentPage(dto.getPage());
        pagination.setTotalItems(totalItems);
        pagination.setTotalCurrentItems(shares.size());
        pagination.setTotalPages(totalPages);
        pagination.setNextPage(nextPage);
        pagination.setAllItems(allShares);

        // Set response data
        response.setShares(shares);
        response.setPaginationResponseDTO(pagination);

        return response;

    }

    @Transactional
    @Override
    public ShareResponseDto getShareById(String id) {
        try {
            Long longId = Long.parseLong(id);

            return this.shareRepository
                    .findById(longId)
                    .map(this.shareMapper::fromModelToResponseDto)
                    .orElseThrow(() -> new ShareNotFoundException("Share not found with id " + longId));
        } catch (IllegalArgumentException e) {
            try {
                UUID uuid = UUID.fromString(id);

                return this.shareRepository
                        .findByUuid(uuid)
                        .map(this.shareMapper::fromModelToResponseDto)
                        .orElseThrow(() -> new ShareNotFoundException("Share not found with uuid " + uuid));

            } catch (NumberFormatException ex) {
                throw new ShareIdNotValidException("Share id not Valid");
            }
        }
    }

}
