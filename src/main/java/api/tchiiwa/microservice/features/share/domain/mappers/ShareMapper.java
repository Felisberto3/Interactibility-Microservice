package api.tchiiwa.microservice.features.share.domain.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import api.tchiiwa.microservice.features.share.application.dtos.ShareCreateRequestDto;
import api.tchiiwa.microservice.features.share.application.dtos.ShareResponseDto;
import api.tchiiwa.microservice.features.share.domain.models.ShareModel;
import api.tchiiwa.microservice.features.share.infrastructure.entity.ShareEntity;
import api.tchiiwa.microservice.imports.user.domain.mappers.UserMapper;
import io.quarkus.runtime.annotations.IgnoreProperty;

@Mapper(componentModel = "cdi", uses = { UserMapper.class })
public interface ShareMapper {

    ShareEntity fromModelToEntity(ShareModel model);

    ShareModel fromEntityToModel(ShareEntity entity);

    ShareResponseDto fromModelToResponseDto(ShareModel model);
}
