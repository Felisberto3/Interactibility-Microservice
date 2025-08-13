package api.tchiiwa.microservice.features.view.infrastructure.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import api.tchiiwa.microservice.features.view.application.ports.out.ViewRepositoryOutPort;
import api.tchiiwa.microservice.features.view.domain.mappers.ViewMapper;
import api.tchiiwa.microservice.features.view.domain.models.ViewModel;
import api.tchiiwa.microservice.features.view.infrastructure.entity.ViewEntity;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ViewRepository implements ViewRepositoryOutPort {
    private PnViewRepository viewRepository;
    private ViewMapper viewMapper;

    @Inject
    public ViewRepository(PnViewRepository viewRepository, ViewMapper viewMapper) {
        this.viewRepository = viewRepository;
        this.viewMapper = viewMapper;
    }

    @Override
    public void create(ViewModel model) {
        ViewEntity viewEntity = viewMapper.fromModelToEntity(model);

        this.viewRepository.persist(viewEntity);
    }

    @Override
    public void delete(Long id) {
        this.viewRepository.deleteById(id);
    }

    @Override
    public List<ViewModel> findAll() {
        return this.viewRepository
                .findAll()
                .stream()
                .map(viewMapper::fromEntityToModel)
                .toList();
    }

    @Override
    public List<ViewModel> findAll(int page, int size) {
        return this.viewRepository
                .findAll()
                .page(page, size)
                .stream()
                .map(viewMapper::fromEntityToModel)
                .toList();
    }

    @Override
    public Optional<ViewModel> findById(Long id) {
        return this.viewRepository
                .findByIdOptional(id)
                .map(viewMapper::fromEntityToModel);
    }

    @Override
    public Optional<ViewModel> findByUuid(UUID uuid) {
        return this.viewRepository
                .find("uuid", uuid)
                .firstResultOptional()
                .map(viewMapper::fromEntityToModel);
    }

}
