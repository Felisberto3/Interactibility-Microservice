package api.tchiiwa.microservice.features.comment.domain.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import api.tchiiwa.microservice.features.comment.application.dtos.CommentResponseDto;
import api.tchiiwa.microservice.features.comment.domain.models.CommentModel;
import api.tchiiwa.microservice.features.comment.infrastructure.entity.CommentEntity;
import api.tchiiwa.microservice.imports.user.domain.mappers.UserMapper;

import java.util.List;

@Mapper(componentModel = "cdi", uses = { UserMapper.class })
public interface CommentMapper {

    // ===== Base methods =====
    @Mapping(target = "parentComment", ignore = true)
    @Mapping(target = "answers", ignore = true)
    CommentEntity fromModelToEntityBase(CommentModel model);

    @Mapping(target = "parentComment", ignore = true)
    @Mapping(target = "answers", ignore = true)
    CommentModel fromEntityToModelBase(CommentEntity entity);

    @Mapping(target = "parentComment", ignore = true)
    @Mapping(target = "answers", ignore = true)
    CommentResponseDto fromModelToResponseDtoBase(CommentModel model);

    // ===== Default methods with manual relationship mapping =====

    default CommentEntity fromModelToEntity(CommentModel commentModel) {
        if (commentModel == null)
            return null;

        CommentEntity entity = fromModelToEntityBase(commentModel);

        if (commentModel.getAnswers() != null && !commentModel.getAnswers().isEmpty()) {
            List<CommentEntity> newAnswers = commentModel.getAnswers()
                    .stream()
                    .map(this::fromModelToEntityBase)
                    .toList();
            entity.setAnswers(newAnswers);
        }

        if (commentModel.getParentComment() != null) {
            entity.setParentComment(fromModelToEntityBase(commentModel.getParentComment()));
        }

        return entity;
    }

    default CommentModel fromEntityToModel(CommentEntity commentEntity) {
        if (commentEntity == null)
            return null;

        CommentModel model = fromEntityToModelBase(commentEntity);

        if (commentEntity.getAnswers() != null && !commentEntity.getAnswers().isEmpty()) {
            List<CommentModel> newAnswers = commentEntity.getAnswers()
                    .stream()
                    .map(this::fromEntityToModelBase)
                    .toList();
            model.setAnswers(newAnswers);
        }

        if (commentEntity.getParentComment() != null) {
            model.setParentComment(fromEntityToModelBase(commentEntity.getParentComment()));
        }

        return model;
    }

    default CommentResponseDto fromModelToResponseDto(CommentModel commentModel) {
        if (commentModel == null)
            return null;

        CommentResponseDto dto = fromModelToResponseDtoBase(commentModel);

        if (commentModel.getAnswers() != null && !commentModel.getAnswers().isEmpty()) {
            List<CommentResponseDto> newAnswers = commentModel.getAnswers()
                    .stream()
                    .map(this::fromModelToResponseDtoBase)
                    .toList();
            dto.setAnswers(newAnswers);
        }

        if (commentModel.getParentComment() != null) {
            dto.setParentComment(fromModelToResponseDtoBase(commentModel.getParentComment()));
        }

        return dto;
    }
}

// @Mapper(componentModel = "cdi", uses = { UserMapper.class })
// public interface CommentMapper {

// // -------- Entity → Model --------
// @Mapping(target = "parentComment", qualifiedByName = "toSummaryModel")
// @Mapping(target = "answers", qualifiedByName = "toSummaryModelList")
// CommentModel fromEntityToModel(CommentEntity entity);

// List<CommentModel> fromEntityListToModelList(List<CommentEntity> entities);

// // -------- Model → Entity --------
// @Mapping(target = "parentComment", ignore = true) // evita loop
// @Mapping(target = "answers", ignore = true) // evita loop
// CommentEntity fromModelToEntity(CommentModel model);

// List<CommentEntity> fromModelListToEntityList(List<CommentModel> models);

// // -------- Model → DTO completo --------
// @Mapping(target = "parentComment", qualifiedByName = "toSummaryDto")
// @Mapping(target = "answers", qualifiedByName = "toSummaryDtoList")
// CommentResponseDto fromModelToResponseDto(CommentModel model);

// List<CommentResponseDto> fromModelListToResponseDtoList(List<CommentModel>
// models);

// // -------- Resumidos (para evitar loop infinito) --------
// @Named("toSummaryModel")
// @Mapping(target = "parentComment", ignore = true)
// @Mapping(target = "answers", ignore = true)
// CommentModel toSummaryModel(CommentEntity entity);

// @Named("toSummaryModelList")
// @IterableMapping(qualifiedByName = "toSummaryModel")
// List<CommentModel> toSummaryModelList(List<CommentEntity> entities);

// @Named("toSummaryDto")
// @Mapping(target = "parentComment", ignore = true)
// @Mapping(target = "answers", ignore = true)
// CommentResponseDto toSummaryDto(CommentModel model);

// @Named("toSummaryDtoList")
// @IterableMapping(qualifiedByName = "toSummaryDto")
// List<CommentResponseDto> toSummaryDtoList(List<CommentModel> models);
// }
