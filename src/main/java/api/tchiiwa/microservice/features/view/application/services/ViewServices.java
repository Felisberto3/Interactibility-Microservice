package api.tchiiwa.microservice.features.view.application.services;

import java.util.List;
import java.util.UUID;

import api.tchiiwa.microservice.features.view.application.dtos.PaginatedViewResponseDto;
import api.tchiiwa.microservice.features.view.application.dtos.PaginationViewRequestDto;
import api.tchiiwa.microservice.features.view.application.dtos.ViewCreateRequestDto;
import api.tchiiwa.microservice.features.view.application.dtos.ViewResponseDto;
import api.tchiiwa.microservice.features.view.application.ports.in.ViewServiceInPort;
import api.tchiiwa.microservice.features.view.domain.exceptions.ViewIdNotValidException;
import api.tchiiwa.microservice.features.view.domain.exceptions.ViewNotFoundException;
import api.tchiiwa.microservice.features.view.domain.mappers.ViewMapper;
import api.tchiiwa.microservice.features.view.domain.models.ViewModel;
import api.tchiiwa.microservice.features.view.infrastructure.repository.ViewRepository;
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
public class ViewServices implements ViewServiceInPort {
    private UserRepository userRepository;
    private ViewRepository viewRepository;
    private ViewMapper viewMapper;
    private CourseRepository courseRepository;

    @Inject
    public ViewServices(UserRepository userRepository, ViewRepository viewRepository, ViewMapper viewMapper,
            CourseRepository courseRepository) {
        this.userRepository = userRepository;
        this.viewRepository = viewRepository;
        this.viewMapper = viewMapper;
        this.courseRepository = courseRepository;
    }

    @Transactional
    @Override
    public void create(ViewCreateRequestDto dto) {
        ViewModel viewModel = new ViewModel();

        viewModel.setTargetId(dto.getTargetId());
        viewModel.setTargetType(dto.getTargetType());

        UserModel userModel = userRepository
                .findByUuid(dto.getUserId())
                .orElseThrow(() -> new UserNotFoundException("User not found with id(UUID) " + dto.getUserId()));

        viewModel.setUser(userModel);

        CourseModel courseModel = this.courseRepository
                .findByUuid(viewModel.getTargetId())
                .orElseThrow(
                        () -> new CourseNotFoundException("course not found with id " + viewModel.getTargetId()));

        Long totalComments = courseModel.getTotalViews() != null ? courseModel.getTotalViews() + 1L : 1L;

        courseModel.setTotalViews(totalComments);

        // create share and update courseEntity
        this.courseRepository.update(courseModel);

        this.viewRepository.create(viewModel);
    }

    @Transactional
    @Override
    public void deleteView(Long id) {
        this.viewRepository
                .findById(id)
                .orElseThrow(() -> new ViewNotFoundException("view not found with id " + id));

        this.viewRepository.delete(id);
    }

    @Transactional
    @Override
    public PaginatedViewResponseDto getAll(PaginationViewRequestDto dto) {
        PaginatedViewResponseDto response = new PaginatedViewResponseDto();

        long allViews = this.viewRepository.findAll().size();

        List<ViewModel> filteredList = this.viewRepository.findAll(
                0,
                Integer.MAX_VALUE);

        List<ViewResponseDto> views = this.viewRepository
                .findAll(dto.getPage(), dto.getSize())
                .stream()
                .map(this.viewMapper::fromModelToResponseDto)
                .toList();

        // Calculate pagination details
        int totalItems = filteredList.size();
        int totalPages = (int) Math.ceil((double) totalItems / dto.getSize());
        Integer nextPage = (dto.getPage() + 1 >= totalPages) ? null : dto.getPage() + 1;

        // Build pagination response
        PaginationResponseDTO pagination = new PaginationResponseDTO();
        pagination.setCurrentPage(dto.getPage());
        pagination.setTotalItems(totalItems);
        pagination.setTotalCurrentItems(views.size());
        pagination.setTotalPages(totalPages);
        pagination.setNextPage(nextPage);
        pagination.setAllItems(allViews);

        // Set response data
        response.setViews(views);
        response.setPaginationResponseDTO(pagination);

        return response;
    }

    @Transactional
    @Override
    public ViewResponseDto getViewById(String id) {
        try {
            UUID uuid = UUID.fromString(id);

            return this.viewRepository
                    .findByUuid(uuid)
                    .map(viewMapper::fromModelToResponseDto)
                    .orElseThrow(() -> new ViewNotFoundException("view not found with uuid " + uuid));
        } catch (IllegalArgumentException e) {
            try {
                Long longId = Long.parseLong(id);

                return this.viewRepository
                        .findById(longId)
                        .map(viewMapper::fromModelToResponseDto)
                        .orElseThrow(() -> new ViewNotFoundException("view not found with id " + longId));
            } catch (NumberFormatException ex) {
                throw new ViewIdNotValidException("View Id is not valid");
            }
        }
    }

}
