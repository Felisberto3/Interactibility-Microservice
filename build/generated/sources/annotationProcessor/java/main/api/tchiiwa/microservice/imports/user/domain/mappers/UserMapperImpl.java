package api.tchiiwa.microservice.imports.user.domain.mappers;

import api.tchiiwa.microservice.imports.user.application.dtos.UserCreateRequestDto;
import api.tchiiwa.microservice.imports.user.application.dtos.UserResponseDto;
import api.tchiiwa.microservice.imports.user.domain.models.UserModel;
import api.tchiiwa.microservice.imports.user.infrastructure.entity.UserEntity;
import jakarta.enterprise.context.ApplicationScoped;
import javax.annotation.processing.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-14T14:03:06+0100",
    comments = "version: 1.6.0, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.14.jar, environment: Java 21.0.7 (Ubuntu)"
)
@ApplicationScoped
public class UserMapperImpl implements UserMapper {

    @Override
    public UserModel fromDtoToModel(UserCreateRequestDto dto) {
        if ( dto == null ) {
            return null;
        }

        UserModel userModel = new UserModel();

        userModel.setId( dto.getId() );
        userModel.setUuid( dto.getUuid() );
        userModel.setName( dto.getName() );
        userModel.setEmail( dto.getEmail() );
        userModel.setAvatarUrl( dto.getAvatarUrl() );
        userModel.setCreatedAt( dto.getCreatedAt() );
        userModel.setUpdatedAt( dto.getUpdatedAt() );
        userModel.setDeletedAt( dto.getDeletedAt() );

        return userModel;
    }

    @Override
    public UserEntity fromModelToEntity(UserModel model) {
        if ( model == null ) {
            return null;
        }

        UserEntity userEntity = new UserEntity();

        userEntity.setId( model.getId() );
        userEntity.setUuid( model.getUuid() );
        userEntity.setName( model.getName() );
        userEntity.setEmail( model.getEmail() );
        userEntity.setAvatarUrl( model.getAvatarUrl() );
        userEntity.setCreatedAt( model.getCreatedAt() );
        userEntity.setUpdatedAt( model.getUpdatedAt() );
        userEntity.setDeletedAt( model.getDeletedAt() );

        return userEntity;
    }

    @Override
    public UserModel fromEntityToModel(UserEntity entity) {
        if ( entity == null ) {
            return null;
        }

        UserModel userModel = new UserModel();

        userModel.setId( entity.getId() );
        userModel.setUuid( entity.getUuid() );
        userModel.setName( entity.getName() );
        userModel.setEmail( entity.getEmail() );
        userModel.setAvatarUrl( entity.getAvatarUrl() );
        userModel.setCreatedAt( entity.getCreatedAt() );
        userModel.setUpdatedAt( entity.getUpdatedAt() );
        userModel.setDeletedAt( entity.getDeletedAt() );

        return userModel;
    }

    @Override
    public UserResponseDto fromModelToDto(UserModel model) {
        if ( model == null ) {
            return null;
        }

        UserResponseDto userResponseDto = new UserResponseDto();

        userResponseDto.setId( model.getId() );
        userResponseDto.setUuid( model.getUuid() );
        userResponseDto.setName( model.getName() );
        userResponseDto.setEmail( model.getEmail() );
        userResponseDto.setAvatarUrl( model.getAvatarUrl() );
        userResponseDto.setCreatedAt( model.getCreatedAt() );
        userResponseDto.setUpdatedAt( model.getUpdatedAt() );

        return userResponseDto;
    }
}
