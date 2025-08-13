package api.tchiiwa.microservice.imports.course.infrastructure.repository;

import api.tchiiwa.microservice.imports.course.infrastructure.entity.CourseEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PnCourseRepository implements PanacheRepository<CourseEntity> {

}
