package api.tchiiwa.microservice.imports.course.application.services;

import java.util.List;
import java.util.UUID;

import api.tchiiwa.microservice.imports.course.application.dtos.CourseResponseDto;
import api.tchiiwa.microservice.imports.course.application.dtos.CreateCourseRequestDto;
import api.tchiiwa.microservice.imports.course.application.dtos.PaginatedCourseDto;
import api.tchiiwa.microservice.imports.course.application.dtos.PaginationCourseRequestDto;
import api.tchiiwa.microservice.imports.course.application.dtos.UpdateCourseRequestDto;
import api.tchiiwa.microservice.imports.course.application.ports.in.CourseServiceInPort;
import api.tchiiwa.microservice.imports.course.domain.exceptions.CourseIdNotValidException;
import api.tchiiwa.microservice.imports.course.domain.exceptions.CourseNotFoundException;
import api.tchiiwa.microservice.imports.course.domain.mappers.CourseMapper;
import api.tchiiwa.microservice.imports.course.domain.models.CourseModel;
import api.tchiiwa.microservice.imports.course.infrastructure.repository.CourseRepository;
import api.tchiiwa.microservice.root.shared.dtos.PaginationResponseDTO;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class CourseServices implements CourseServiceInPort {
    private CourseMapper courseMapper;
    private CourseRepository courseRepository;

    public CourseServices(CourseMapper courseMapper, CourseRepository courseRepository) {
        this.courseMapper = courseMapper;
        this.courseRepository = courseRepository;
    }

    @Transactional
    @Override
    public void create(CreateCourseRequestDto dto) {

        boolean exitId = this.courseRepository.findById(dto.getId()).isPresent();
        boolean exitUuid = this.courseRepository.findByUuid(dto.getUuid()).isPresent();

        if (exitId || exitUuid) {
            throw new CourseNotFoundException("Course id already exit");
        }

        CourseModel courseModel = courseMapper.fromRequestDtoToModel(dto);

        this.courseRepository.create(courseModel);
    }

    @Transactional
    @Override
    public void delete(Long id) {
        this.courseRepository
                .findById(id)
                .orElseThrow(() -> new CourseNotFoundException("Course not found with id " + id));

        this.courseRepository.delete(id);

    }

    @Transactional
    @Override
    public PaginatedCourseDto findAll(PaginationCourseRequestDto dto) {
        PaginatedCourseDto response = new PaginatedCourseDto();

        long allCourses = this.courseRepository.findAll().size();

        List<CourseModel> filteredList = this.courseRepository.findAll(
                0,
                Integer.MAX_VALUE);

        List<CourseResponseDto> courses = this.courseRepository
                .findAll(dto.getPage(), dto.getSize())
                .stream()
                .map(courseMapper::fromModelToDto)
                .toList();

        // Calculate pagination details
        int totalItems = filteredList.size();
        int totalPages = (int) Math.ceil((double) totalItems / dto.getSize());
        Integer nextPage = (dto.getPage() + 1 >= totalPages) ? null : dto.getPage() + 1;

        // Build pagination response
        PaginationResponseDTO pagination = new PaginationResponseDTO();
        pagination.setCurrentPage(dto.getPage());
        pagination.setTotalItems(totalItems);
        pagination.setTotalCurrentItems(courses.size());
        pagination.setTotalPages(totalPages);
        pagination.setNextPage(nextPage);
        pagination.setAllItems(allCourses);

        // Set response data
        response.setCourses(courses);
        response.setPaginationResponseDTO(pagination);

        return response;
    }

    @Transactional
    @Override
    public CourseResponseDto findById(String id) {
        try {
            UUID uuid = UUID.fromString(id);

            return this.courseRepository
                    .findByUuid(uuid)
                    .map(courseMapper::fromModelToDto)
                    .orElseThrow(() -> new CourseNotFoundException("Course not found exception with uuid " + uuid));

        } catch (IllegalArgumentException e) {

            try {

                Long longId = Long.parseLong(id);

                return this.courseRepository
                        .findById(longId)
                        .map(courseMapper::fromModelToDto)
                        .orElseThrow(
                                () -> new CourseNotFoundException("Course not found exception with uuid " + longId));

            } catch (NumberFormatException ex) {
                throw new CourseIdNotValidException("Course id is not valid");
            }
        }
    }

    @Transactional
    @Override
    public void update(Long id, UpdateCourseRequestDto dto) {
        this.courseRepository
                .findById(id)
                .orElseThrow(() -> new CourseNotFoundException("Course not found with id " + id));

        var courseModel = new CourseModel();

        courseModel.setId(id);

        if (dto.getTitle() != null) {
            courseModel.setTitle(dto.getTitle());
        }

        if (dto.getTotalComments() != null) {
            courseModel.setTotalComments(dto.getTotalComments());
        }

        if (dto.getTotalShares() != null) {
            courseModel.setTotalShares(dto.getTotalShares());
        }

        if (dto.getTotalViews() != null) {
            courseModel.setTotalViews(dto.getTotalViews());
        }

        if (dto.getUpdatedAt() != null) {
            courseModel.setUpdatedAt(dto.getUpdatedAt());
        }
        if (dto.getDeletedAt() != null) {
            courseModel.setDeletedAt(dto.getDeletedAt());
        }

        this.courseRepository.update(courseModel);
    }

}
