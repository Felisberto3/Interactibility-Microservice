package api.tchiiwa.microservice.features.comment.domain.mappers;

import api.tchiiwa.microservice.features.comment.application.dtos.CommentResponseDto;
import api.tchiiwa.microservice.features.comment.domain.models.CommentModel;
import api.tchiiwa.microservice.features.comment.infrastructure.entity.CommentEntity;
import api.tchiiwa.microservice.imports.user.domain.mappers.UserMapper;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import javax.annotation.processing.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-14T18:04:55+0100",
    comments = "version: 1.6.0, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.14.jar, environment: Java 21.0.7 (Ubuntu)"
)
@ApplicationScoped
public class CommentMapperImpl implements CommentMapper {

    @Inject
    private UserMapper userMapper;

    @Override
    public CommentEntity fromModelToEntityBase(CommentModel model) {
        if ( model == null ) {
            return null;
        }

        CommentEntity commentEntity = new CommentEntity();

        commentEntity.setId( model.getId() );
        commentEntity.setUuid( model.getUuid() );
        commentEntity.setContent( model.getContent() );
        commentEntity.setUser( userMapper.fromModelToEntity( model.getUser() ) );
        commentEntity.setTargetId( model.getTargetId() );
        commentEntity.setTargetTypeEnum( model.getTargetTypeEnum() );
        commentEntity.setTotalReplies( model.getTotalReplies() );
        commentEntity.setCreatedAt( model.getCreatedAt() );
        commentEntity.setUpdateAt( model.getUpdateAt() );
        commentEntity.setDeletedAt( model.getDeletedAt() );

        return commentEntity;
    }

    @Override
    public CommentModel fromEntityToModelBase(CommentEntity entity) {
        if ( entity == null ) {
            return null;
        }

        CommentModel commentModel = new CommentModel();

        commentModel.setId( entity.getId() );
        commentModel.setUuid( entity.getUuid() );
        commentModel.setContent( entity.getContent() );
        commentModel.setUser( userMapper.fromEntityToModel( entity.getUser() ) );
        commentModel.setTargetId( entity.getTargetId() );
        commentModel.setTargetTypeEnum( entity.getTargetTypeEnum() );
        commentModel.setTotalReplies( entity.getTotalReplies() );
        commentModel.setCreatedAt( entity.getCreatedAt() );
        commentModel.setUpdateAt( entity.getUpdateAt() );
        commentModel.setDeletedAt( entity.getDeletedAt() );

        return commentModel;
    }

    @Override
    public CommentResponseDto fromModelToResponseDtoBase(CommentModel model) {
        if ( model == null ) {
            return null;
        }

        CommentResponseDto commentResponseDto = new CommentResponseDto();

        commentResponseDto.setId( model.getId() );
        commentResponseDto.setUuid( model.getUuid() );
        commentResponseDto.setContent( model.getContent() );
        commentResponseDto.setUser( userMapper.fromModelToDto( model.getUser() ) );
        commentResponseDto.setTargetId( model.getTargetId() );
        commentResponseDto.setTargetTypeEnum( model.getTargetTypeEnum() );
        commentResponseDto.setTotalReplies( model.getTotalReplies() );
        commentResponseDto.setCreatedAt( model.getCreatedAt() );
        commentResponseDto.setUpdateAt( model.getUpdateAt() );
        commentResponseDto.setDeletedAt( model.getDeletedAt() );

        return commentResponseDto;
    }
}
