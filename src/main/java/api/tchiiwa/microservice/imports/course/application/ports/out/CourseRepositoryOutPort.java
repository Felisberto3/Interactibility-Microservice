package api.tchiiwa.microservice.imports.course.application.ports.out;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import api.tchiiwa.microservice.imports.course.domain.models.CourseModel;

public interface CourseRepositoryOutPort {
    void create(CourseModel model);

    // void delete(Long id);
    void delete(UUID uuid);

    Optional<CourseModel> findByUuid(UUID uuid);

    Optional<CourseModel> findById(Long id);

    List<CourseModel> findAll();

    List<CourseModel> findAll(int page, int size);

    void update(CourseModel model);

}
