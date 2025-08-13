package api.tchiiwa.microservice.imports.course.domain.mappers;

import org.mapstruct.Mapper;

import api.tchiiwa.microservice.imports.course.application.dtos.CourseResponseDto;
import api.tchiiwa.microservice.imports.course.application.dtos.CreateCourseRequestDto;
import api.tchiiwa.microservice.imports.course.domain.models.CourseModel;
import api.tchiiwa.microservice.imports.course.infrastructure.entity.CourseEntity;

@Mapper(componentModel = "cdi")
public interface CourseMapper {
    CourseModel fromRequestDtoToModel(CreateCourseRequestDto dto);

    CourseEntity fromModelToEntity(CourseModel model);

    CourseModel fromEntityToModel(CourseEntity entity);

    CourseResponseDto fromModelToDto(CourseModel model);
}
