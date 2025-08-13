package api.tchiiwa.microservice.imports.course.domain.mappers;

import api.tchiiwa.microservice.imports.course.application.dtos.CourseResponseDto;
import api.tchiiwa.microservice.imports.course.application.dtos.CreateCourseRequestDto;
import api.tchiiwa.microservice.imports.course.domain.models.CourseModel;
import api.tchiiwa.microservice.imports.course.infrastructure.entity.CourseEntity;
import jakarta.enterprise.context.ApplicationScoped;
import javax.annotation.processing.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-13T12:25:23+0100",
    comments = "version: 1.6.0, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.14.jar, environment: Java 21.0.7 (Ubuntu)"
)
@ApplicationScoped
public class CourseMapperImpl implements CourseMapper {

    @Override
    public CourseModel fromRequestDtoToModel(CreateCourseRequestDto dto) {
        if ( dto == null ) {
            return null;
        }

        CourseModel courseModel = new CourseModel();

        courseModel.setId( dto.getId() );
        courseModel.setUuid( dto.getUuid() );
        courseModel.setTitle( dto.getTitle() );
        courseModel.setTotalComments( dto.getTotalComments() );
        courseModel.setTotalShares( dto.getTotalShares() );
        courseModel.setTotalViews( dto.getTotalViews() );
        courseModel.setCreatedAt( dto.getCreatedAt() );
        courseModel.setUpdatedAt( dto.getUpdatedAt() );
        courseModel.setDeletedAt( dto.getDeletedAt() );

        return courseModel;
    }

    @Override
    public CourseEntity fromModelToEntity(CourseModel model) {
        if ( model == null ) {
            return null;
        }

        CourseEntity courseEntity = new CourseEntity();

        courseEntity.setId( model.getId() );
        courseEntity.setUuid( model.getUuid() );
        courseEntity.setTitle( model.getTitle() );
        courseEntity.setTotalComments( model.getTotalComments() );
        courseEntity.setTotalShares( model.getTotalShares() );
        courseEntity.setTotalViews( model.getTotalViews() );
        courseEntity.setCreatedAt( model.getCreatedAt() );
        courseEntity.setUpdatedAt( model.getUpdatedAt() );
        courseEntity.setDeletedAt( model.getDeletedAt() );

        return courseEntity;
    }

    @Override
    public CourseModel fromEntityToModel(CourseEntity entity) {
        if ( entity == null ) {
            return null;
        }

        CourseModel courseModel = new CourseModel();

        courseModel.setId( entity.getId() );
        courseModel.setUuid( entity.getUuid() );
        courseModel.setTitle( entity.getTitle() );
        courseModel.setTotalComments( entity.getTotalComments() );
        courseModel.setTotalShares( entity.getTotalShares() );
        courseModel.setTotalViews( entity.getTotalViews() );
        courseModel.setCreatedAt( entity.getCreatedAt() );
        courseModel.setUpdatedAt( entity.getUpdatedAt() );
        courseModel.setDeletedAt( entity.getDeletedAt() );

        return courseModel;
    }

    @Override
    public CourseResponseDto fromModelToDto(CourseModel model) {
        if ( model == null ) {
            return null;
        }

        CourseResponseDto courseResponseDto = new CourseResponseDto();

        courseResponseDto.setId( model.getId() );
        courseResponseDto.setUuid( model.getUuid() );
        courseResponseDto.setTitle( model.getTitle() );
        courseResponseDto.setTotalComments( model.getTotalComments() );
        courseResponseDto.setTotalShares( model.getTotalShares() );
        courseResponseDto.setTotalViews( model.getTotalViews() );
        courseResponseDto.setCreatedAt( model.getCreatedAt() );
        courseResponseDto.setUpdatedAt( model.getUpdatedAt() );
        courseResponseDto.setDeletedAt( model.getDeletedAt() );

        return courseResponseDto;
    }
}
