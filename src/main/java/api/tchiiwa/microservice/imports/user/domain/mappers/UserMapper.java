package api.tchiiwa.microservice.imports.user.domain.mappers;

import org.mapstruct.Mapper;

import api.tchiiwa.microservice.imports.user.application.dtos.UserCreateRequestDto;
import api.tchiiwa.microservice.imports.user.application.dtos.UserResponseDto;
import api.tchiiwa.microservice.imports.user.domain.models.UserModel;
import api.tchiiwa.microservice.imports.user.infrastructure.entity.UserEntity;

@Mapper(componentModel = "cdi")
public interface UserMapper {
    UserModel fromDtoToModel(UserCreateRequestDto dto);

    UserEntity fromModelToEntity(UserModel model);

    UserModel fromEntityToModel(UserEntity entity);

    UserResponseDto fromModelToDto(UserModel model);
}
