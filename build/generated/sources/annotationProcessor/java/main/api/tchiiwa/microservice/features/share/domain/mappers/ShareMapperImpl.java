package api.tchiiwa.microservice.features.share.domain.mappers;

import api.tchiiwa.microservice.features.share.application.dtos.ShareResponseDto;
import api.tchiiwa.microservice.features.share.domain.models.ShareModel;
import api.tchiiwa.microservice.features.share.infrastructure.entity.ShareEntity;
import api.tchiiwa.microservice.imports.user.domain.mappers.UserMapper;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import javax.annotation.processing.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-14T14:03:06+0100",
    comments = "version: 1.6.0, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.14.jar, environment: Java 21.0.7 (Ubuntu)"
)
@ApplicationScoped
public class ShareMapperImpl implements ShareMapper {

    @Inject
    private UserMapper userMapper;

    @Override
    public ShareEntity fromModelToEntity(ShareModel model) {
        if ( model == null ) {
            return null;
        }

        ShareEntity shareEntity = new ShareEntity();

        shareEntity.setId( model.getId() );
        shareEntity.setUuid( model.getUuid() );
        shareEntity.setUser( userMapper.fromModelToEntity( model.getUser() ) );
        shareEntity.setTargetType( model.getTargetType() );
        shareEntity.setSharedTo( model.getSharedTo() );
        shareEntity.setCreatedAt( model.getCreatedAt() );
        shareEntity.setUpdateAt( model.getUpdateAt() );
        shareEntity.setDeletedAt( model.getDeletedAt() );
        shareEntity.setTargetId( model.getTargetId() );

        return shareEntity;
    }

    @Override
    public ShareModel fromEntityToModel(ShareEntity entity) {
        if ( entity == null ) {
            return null;
        }

        ShareModel shareModel = new ShareModel();

        shareModel.setId( entity.getId() );
        shareModel.setUuid( entity.getUuid() );
        shareModel.setUser( userMapper.fromEntityToModel( entity.getUser() ) );
        shareModel.setTargetType( entity.getTargetType() );
        shareModel.setSharedTo( entity.getSharedTo() );
        shareModel.setCreatedAt( entity.getCreatedAt() );
        shareModel.setUpdateAt( entity.getUpdateAt() );
        shareModel.setDeletedAt( entity.getDeletedAt() );
        shareModel.setTargetId( entity.getTargetId() );

        return shareModel;
    }

    @Override
    public ShareResponseDto fromModelToResponseDto(ShareModel model) {
        if ( model == null ) {
            return null;
        }

        ShareResponseDto shareResponseDto = new ShareResponseDto();

        shareResponseDto.setId( model.getId() );
        shareResponseDto.setUuid( model.getUuid() );
        shareResponseDto.setUser( model.getUser() );
        shareResponseDto.setTargetType( model.getTargetType() );
        shareResponseDto.setSharedTo( model.getSharedTo() );
        shareResponseDto.setCreatedAt( model.getCreatedAt() );
        shareResponseDto.setUpdateAt( model.getUpdateAt() );

        return shareResponseDto;
    }
}
