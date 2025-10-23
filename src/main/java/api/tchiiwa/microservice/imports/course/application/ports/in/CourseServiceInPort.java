package api.tchiiwa.microservice.imports.course.application.ports.in;

import java.util.UUID;

import api.tchiiwa.microservice.imports.course.application.dtos.CourseResponseDto;
import api.tchiiwa.microservice.imports.course.application.dtos.CreateCourseRequestDto;
import api.tchiiwa.microservice.imports.course.application.dtos.PaginatedCourseDto;
import api.tchiiwa.microservice.imports.course.application.dtos.PaginationCourseRequestDto;
import api.tchiiwa.microservice.imports.course.application.dtos.UpdateCourseRequestDto;

public interface CourseServiceInPort {
    // void create(CreateCourseRequestDto dto);

    void create(UUID uuid);

    void delete(UUID uuid);

    CourseResponseDto findById(String id);

    PaginatedCourseDto findAll(PaginationCourseRequestDto dto);

    void update(Long id, UpdateCourseRequestDto dto);
}
