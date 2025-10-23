package api.tchiiwa.microservice.imports.user.domain.mappers;

import api.tchiiwa.microservice.imports.user.application.dtos.UserCreateRequestDto;
import api.tchiiwa.microservice.imports.user.application.dtos.UserResponseDto;
import api.tchiiwa.microservice.imports.user.domain.models.UserModel;
import api.tchiiwa.microservice.imports.user.infrastructure.entity.UserEntity;
import jakarta.enterprise.context.ApplicationScoped;
import javax.annotation.processing.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-23T16:33:28+0100",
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
        userEntity.setRefUuid( model.getRefUuid() );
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
        userModel.setRefUuid( entity.getRefUuid() );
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

        userResponseDto.setRefUuid( model.getRefUuid() );
        userResponseDto.setCreatedAt( model.getCreatedAt() );
        userResponseDto.setUpdatedAt( model.getUpdatedAt() );

        return userResponseDto;
    }
}
