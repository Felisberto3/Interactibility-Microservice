package api.tchiiwa.microservice.features.view.domain.mappers;

import org.mapstruct.Mapper;

import api.tchiiwa.microservice.features.view.application.dtos.ViewResponseDto;
import api.tchiiwa.microservice.features.view.domain.models.ViewModel;
import api.tchiiwa.microservice.features.view.infrastructure.entity.ViewEntity;
import api.tchiiwa.microservice.imports.user.domain.mappers.UserMapper;

@Mapper(componentModel = "cdi", uses = { UserMapper.class })
public interface ViewMapper {
    ViewEntity fromModelToEntity(ViewModel model);

    ViewModel fromEntityToModel(ViewEntity entity);

    ViewResponseDto fromModelToResponseDto(ViewModel model);
}
