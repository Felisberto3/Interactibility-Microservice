package api.tchiiwa.microservice.imports.course.domain.mappers;

import api.tchiiwa.microservice.imports.course.application.dtos.CourseResponseDto;
import api.tchiiwa.microservice.imports.course.application.dtos.CreateCourseRequestDto;
import api.tchiiwa.microservice.imports.course.domain.models.CourseModel;
import api.tchiiwa.microservice.imports.course.infrastructure.entity.CourseEntity;
import jakarta.enterprise.context.ApplicationScoped;
import javax.annotation.processing.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-23T16:07:56+0100",
    comments = "version: 1.6.0, compiler: Eclipse JDT (IDE) 3.44.0.v20251001-1143, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@ApplicationScoped
public class CourseMapperImpl implements CourseMapper {

    @Override
    public CourseModel fromRequestDtoToModel(CreateCourseRequestDto dto) {
        if ( dto == null ) {
            return null;
        }

        CourseModel courseModel = new CourseModel();

        courseModel.setCreatedAt( dto.getCreatedAt() );
        courseModel.setDeletedAt( dto.getDeletedAt() );
        courseModel.setId( dto.getId() );
        courseModel.setTitle( dto.getTitle() );
        courseModel.setTotalComments( dto.getTotalComments() );
        courseModel.setTotalShares( dto.getTotalShares() );
        courseModel.setTotalViews( dto.getTotalViews() );
        courseModel.setUpdatedAt( dto.getUpdatedAt() );

        return courseModel;
    }

    @Override
    public CourseEntity fromModelToEntity(CourseModel model) {
        if ( model == null ) {
            return null;
        }

        CourseEntity courseEntity = new CourseEntity();

        courseEntity.setCreatedAt( model.getCreatedAt() );
        courseEntity.setDeletedAt( model.getDeletedAt() );
        courseEntity.setId( model.getId() );
        courseEntity.setRefUuid( model.getRefUuid() );
        courseEntity.setTitle( model.getTitle() );
        courseEntity.setTotalComments( model.getTotalComments() );
        courseEntity.setTotalShares( model.getTotalShares() );
        courseEntity.setTotalViews( model.getTotalViews() );
        courseEntity.setUpdatedAt( model.getUpdatedAt() );

        return courseEntity;
    }

    @Override
    public CourseModel fromEntityToModel(CourseEntity entity) {
        if ( entity == null ) {
            return null;
        }

        CourseModel courseModel = new CourseModel();

        courseModel.setCreatedAt( entity.getCreatedAt() );
        courseModel.setDeletedAt( entity.getDeletedAt() );
        courseModel.setId( entity.getId() );
        courseModel.setRefUuid( entity.getRefUuid() );
        courseModel.setTitle( entity.getTitle() );
        courseModel.setTotalComments( entity.getTotalComments() );
        courseModel.setTotalShares( entity.getTotalShares() );
        courseModel.setTotalViews( entity.getTotalViews() );
        courseModel.setUpdatedAt( entity.getUpdatedAt() );

        return courseModel;
    }

    @Override
    public CourseResponseDto fromModelToDto(CourseModel model) {
        if ( model == null ) {
            return null;
        }

        CourseResponseDto courseResponseDto = new CourseResponseDto();

        courseResponseDto.setCreatedAt( model.getCreatedAt() );
        courseResponseDto.setDeletedAt( model.getDeletedAt() );
        courseResponseDto.setId( model.getId() );
        courseResponseDto.setRefUuid( model.getRefUuid() );
        courseResponseDto.setTitle( model.getTitle() );
        courseResponseDto.setTotalComments( model.getTotalComments() );
        courseResponseDto.setTotalShares( model.getTotalShares() );
        courseResponseDto.setTotalViews( model.getTotalViews() );
        courseResponseDto.setUpdatedAt( model.getUpdatedAt() );

        return courseResponseDto;
    }
}
