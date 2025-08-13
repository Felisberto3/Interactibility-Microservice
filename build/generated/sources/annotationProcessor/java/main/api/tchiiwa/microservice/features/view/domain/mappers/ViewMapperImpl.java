package api.tchiiwa.microservice.features.view.domain.mappers;

import api.tchiiwa.microservice.features.view.application.dtos.ViewResponseDto;
import api.tchiiwa.microservice.features.view.domain.models.ViewModel;
import api.tchiiwa.microservice.features.view.infrastructure.entity.ViewEntity;
import api.tchiiwa.microservice.imports.user.domain.mappers.UserMapper;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import javax.annotation.processing.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-13T12:25:23+0100",
    comments = "version: 1.6.0, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.14.jar, environment: Java 21.0.7 (Ubuntu)"
)
@ApplicationScoped
public class ViewMapperImpl implements ViewMapper {

    @Inject
    private UserMapper userMapper;

    @Override
    public ViewEntity fromModelToEntity(ViewModel model) {
        if ( model == null ) {
            return null;
        }

        ViewEntity viewEntity = new ViewEntity();

        viewEntity.setId( model.getId() );
        viewEntity.setUuid( model.getUuid() );
        viewEntity.setUser( userMapper.fromModelToEntity( model.getUser() ) );
        viewEntity.setTargetId( model.getTargetId() );
        viewEntity.setTargetType( model.getTargetType() );
        viewEntity.setViewedAt( model.getViewedAt() );
        viewEntity.setUpdatedAt( model.getUpdatedAt() );
        viewEntity.setDeletedAt( model.getDeletedAt() );

        return viewEntity;
    }

    @Override
    public ViewModel fromEntityToModel(ViewEntity entity) {
        if ( entity == null ) {
            return null;
        }

        ViewModel viewModel = new ViewModel();

        viewModel.setId( entity.getId() );
        viewModel.setUuid( entity.getUuid() );
        viewModel.setTargetId( entity.getTargetId() );
        viewModel.setTargetType( entity.getTargetType() );
        viewModel.setViewedAt( entity.getViewedAt() );
        viewModel.setUpdatedAt( entity.getUpdatedAt() );
        viewModel.setDeletedAt( entity.getDeletedAt() );
        viewModel.setUser( userMapper.fromEntityToModel( entity.getUser() ) );

        return viewModel;
    }

    @Override
    public ViewResponseDto fromModelToResponseDto(ViewModel model) {
        if ( model == null ) {
            return null;
        }

        ViewResponseDto viewResponseDto = new ViewResponseDto();

        viewResponseDto.setId( model.getId() );
        viewResponseDto.setUuid( model.getUuid() );
        viewResponseDto.setUser( userMapper.fromModelToDto( model.getUser() ) );
        viewResponseDto.setTargetId( model.getTargetId() );
        viewResponseDto.setTargetType( model.getTargetType() );
        viewResponseDto.setViewedAt( model.getViewedAt() );
        viewResponseDto.setUpdatedAt( model.getUpdatedAt() );
        viewResponseDto.setDeletedAt( model.getDeletedAt() );

        return viewResponseDto;
    }
}
