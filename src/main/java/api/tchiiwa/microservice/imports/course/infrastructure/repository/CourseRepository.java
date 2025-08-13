package api.tchiiwa.microservice.imports.course.infrastructure.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import api.tchiiwa.microservice.imports.course.application.ports.out.CourseRepositoryOutPort;
import api.tchiiwa.microservice.imports.course.domain.exceptions.CourseNotFoundException;
import api.tchiiwa.microservice.imports.course.domain.mappers.CourseMapper;
import api.tchiiwa.microservice.imports.course.domain.models.CourseModel;
import api.tchiiwa.microservice.imports.course.infrastructure.entity.CourseEntity;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class CourseRepository implements CourseRepositoryOutPort {
    private PnCourseRepository courseRepository;
    private CourseMapper courseMapper;

    public CourseRepository(PnCourseRepository courseRepository, CourseMapper courseMapper) {
        this.courseRepository = courseRepository;
        this.courseMapper = courseMapper;
    }

    @Override
    public void create(CourseModel model) {
        CourseEntity courseEntity = courseMapper.fromModelToEntity(model);

        this.courseRepository.persist(courseEntity);

    }

    @Override
    public void delete(Long id) {
        this.courseRepository.deleteById(id);

    }

    @Override
    public List<CourseModel> findAll() {
        return this.courseRepository
                .findAll()
                .stream()
                .map(courseMapper::fromEntityToModel)
                .toList();
    }

    @Override
    public List<CourseModel> findAll(int page, int size) {
        return this.courseRepository
                .findAll()
                .page(page, size)
                .stream()
                .map(courseMapper::fromEntityToModel)
                .toList();
    }

    @Override
    public Optional<CourseModel> findById(Long id) {
        return courseRepository.findByIdOptional(id)
                .map(courseMapper::fromEntityToModel);
    }

    @Override
    public Optional<CourseModel> findByUuid(UUID uuid) {
        return courseRepository.find("uuid", uuid)
                .firstResultOptional()
                .map(courseMapper::fromEntityToModel);
    }

    @Override
    public void update(CourseModel model) {

        CourseEntity courseEntity = courseRepository
                .findByIdOptional(model.getId())
                .orElseThrow(() -> new CourseNotFoundException("Course not found with id " + model.getId()));

        if (model.getTitle() != null) {
            courseEntity.setTitle(model.getTitle());
        }

        if (model.getTotalComments() != null) {
            courseEntity.setTotalComments(model.getTotalComments());
        }

        if (model.getTotalShares() != null) {
            courseEntity.setTotalShares(model.getTotalShares());
        }

        if (model.getTotalViews() != null) {
            courseEntity.setTotalViews(model.getTotalViews());
        }

        if (model.getUpdatedAt() != null) {
            courseEntity.setUpdatedAt(model.getUpdatedAt());
        }
        if (model.getDeletedAt() != null) {
            courseEntity.setDeletedAt(model.getDeletedAt());
        }

    }

}
